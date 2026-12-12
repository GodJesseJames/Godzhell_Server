import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;

public final class Region2 {
    public static final int PLANE_COUNT = 4;
    public static final int CHUNKS_PER_AXIS = 13;
    private static final Map<Player, ActiveRegion> ACTIVE_REGIONS = new WeakHashMap<>();
    private static final Map<String, Template> SESSION_TEMPLATES = new HashMap<>();

    private Region2() {
    }

	public static void load() {
		Region.load();
	}

    public static Template copyRegion(int sourceRegionId, int destinationRegionId) {
        int sourceRegionX = RegionHelper.getRegionXFromId(sourceRegionId);
        int sourceRegionY = RegionHelper.getRegionYFromId(sourceRegionId);
        int destinationRegionX = RegionHelper.getRegionXFromId(destinationRegionId);
        int destinationRegionY = RegionHelper.getRegionYFromId(destinationRegionId);

        // The source X chunk coordinate uses 10 bits in packet 241.
        if (sourceRegionX > 127) {
            throw new IllegalArgumentException("Source region X is outside packet 241's supported range");
        }

        Chunk[][][] chunks = new Chunk[8][8][PLANE_COUNT];
        int sourceBaseX = sourceRegionX * 64;
        int sourceBaseY = sourceRegionY * 64;
        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                for (int plane = 0; plane < PLANE_COUNT; plane++) {
                    chunks[x][y][plane] = new Chunk(sourceBaseX + x * 8, sourceBaseY + y * 8, plane, 0);
                }
            }
        }
        return new Template(destinationRegionX * 8, destinationRegionY * 8, chunks);
    }

    public static void enterRegion(Player player, Template template) {
        Objects.requireNonNull(player, "player");
        Objects.requireNonNull(template, "template");
        template.validateSourceRegions();
        synchronized (ACTIVE_REGIONS) {
            String playerKey = getPlayerKey(player);
            if (playerKey != null) {
                SESSION_TEMPLATES.put(playerKey, template);
            }
            ACTIVE_REGIONS.put(player, new ActiveRegion(template,
                    template.containsTile(player.absX, player.absY)));
        }
    }

    public static void leaveRegion(Player player) {
        Objects.requireNonNull(player, "player");
        synchronized (ACTIVE_REGIONS) {
            ACTIVE_REGIONS.put(player, new ActiveRegion(null, false));
        }
    }

    public static void updateRegionState(Player player) {
        Objects.requireNonNull(player, "player");
        synchronized (ACTIVE_REGIONS) {
            ActiveRegion activeRegion = ACTIVE_REGIONS.get(player);
            if (activeRegion == null || activeRegion.template == null) {
                Template rememberedTemplate = SESSION_TEMPLATES.get(getPlayerKey(player));
                if (rememberedTemplate == null || !rememberedTemplate.containsTile(player.absX, player.absY)) {
                    return;
                }
                activeRegion = new ActiveRegion(rememberedTemplate, true);
                ACTIVE_REGIONS.put(player, activeRegion);
            }
            if (activeRegion.template.containsTile(player.absX, player.absY)) {
                activeRegion.hasEnteredTemplate = true;
            } else if (activeRegion.hasEnteredTemplate) {
                ACTIVE_REGIONS.put(player, new ActiveRegion(null, false));
            }
        }
    }

    private static String getPlayerKey(Player player) {
        return player.playerName == null ? null : player.playerName.toLowerCase(Locale.ROOT);
    }

    static Template getActiveTemplate(Player player) {
        synchronized (ACTIVE_REGIONS) {
            ActiveRegion activeRegion = ACTIVE_REGIONS.get(player);
            return activeRegion == null ? null : activeRegion.template;
        }
    }

    public static boolean hasPendingMapUpdate(Player player) {
        synchronized (ACTIVE_REGIONS) {
            ActiveRegion activeRegion = ACTIVE_REGIONS.get(player);
            return activeRegion != null && activeRegion.pendingMapUpdate;
        }
    }

    public static int getClipping(Player player, int x, int y, int plane) {
        Objects.requireNonNull(player, "player");
        updateRegionState(player);
        if (plane > 3) {
            plane = 0;
        }
        if (plane < 0) {
            return 0;
        }
        Template template = getActiveTemplate(player);
        return template == null ? Region.getClipping(x, y, plane) : template.getClipping(x, y, plane);
    }

    public static void clearPendingMapUpdate(Player player) {
        synchronized (ACTIVE_REGIONS) {
            ActiveRegion activeRegion = ACTIVE_REGIONS.get(player);
            if (activeRegion == null) {
                return;
            }
            activeRegion.pendingMapUpdate = false;
            if (activeRegion.template == null) {
                ACTIVE_REGIONS.remove(player);
            }
        }
    }

    public static void writeMapRegionPacket(stream output, int mapRegionX, int mapRegionY,
                                            Template template) {
        Objects.requireNonNull(output, "output");
        Objects.requireNonNull(template, "template");

        output.createFrameVarSizeWord(241);
        output.writeWordA(mapRegionY + 6);
        output.initBitAccess();
        for (int plane = 0; plane < PLANE_COUNT; plane++) {
            for (int x = 0; x < CHUNKS_PER_AXIS; x++) {
                for (int y = 0; y < CHUNKS_PER_AXIS; y++) {
                    Chunk chunk = template.getChunk(mapRegionX + x, mapRegionY + y, plane);
                    output.writeBits(1, chunk == null ? 0 : 1);
                    if (chunk != null) {
                        output.writeBits(26, chunk.toTemplateBits());
                    }
                }
            }
        }
        output.finishBitAccess();
        output.writeWord(mapRegionX + 6);
        output.endFrameVarSizeWord();
    }

    private static final class ActiveRegion {
        private final Template template;
        private boolean pendingMapUpdate = true;
        private boolean hasEnteredTemplate;

        private ActiveRegion(Template template, boolean hasEnteredTemplate) {
            this.template = template;
            this.hasEnteredTemplate = hasEnteredTemplate;
        }
    }

    private static final int[] WALL_CLIPPING_FLAGS = {1, 2, 4, 8, 16, 32, 64, 128};
    private static final int[] PROJECTILE_CLIPPING_FLAGS = {512, 1024, 2048, 4096, 8192, 16384, 32768, 65536};

    static int rotateClipping(int clipping, int rotation) {
        int normalizedRotation = rotation & 3;
        if (normalizedRotation == 0) {
            return clipping;
        }

        int directionalFlags = 0;
        for (int i = 0; i < WALL_CLIPPING_FLAGS.length; i++) {
            directionalFlags |= WALL_CLIPPING_FLAGS[i] | PROJECTILE_CLIPPING_FLAGS[i];
        }
        int rotated = clipping & ~directionalFlags;
        int flagOffset = normalizedRotation * 2;
        for (int i = 0; i < WALL_CLIPPING_FLAGS.length; i++) {
            int destinationFlag = (i + flagOffset) & 7;
            if ((clipping & WALL_CLIPPING_FLAGS[i]) != 0) {
                rotated |= WALL_CLIPPING_FLAGS[destinationFlag];
            }
            if ((clipping & PROJECTILE_CLIPPING_FLAGS[i]) != 0) {
                rotated |= PROJECTILE_CLIPPING_FLAGS[destinationFlag];
            }
        }
        return rotated;
    }

    public static final class Chunk {
        private final int sourceX;
        private final int sourceY;
        private final int sourcePlane;
        private final int rotation;

        public Chunk(int sourceX, int sourceY, int sourcePlane, int rotation) {
            if (sourceX < 0 || sourceX > 0x3fff || sourceY < 0 || sourceY > 0x3fff) {
                throw new IllegalArgumentException("Source tile coordinates must fit in 14 bits");
            }
            if (sourcePlane < 0 || sourcePlane >= PLANE_COUNT) {
                throw new IllegalArgumentException("Source plane must be between 0 and 3");
            }
            if (rotation < 0 || rotation > 3) {
                throw new IllegalArgumentException("Rotation must be between 0 and 3");
            }
            this.sourceX = sourceX;
            this.sourceY = sourceY;
            this.sourcePlane = sourcePlane;
            this.rotation = rotation;
        }

        private int toTemplateBits() {
            return (sourcePlane << 24) | ((sourceX >> 3) << 14) | ((sourceY >> 3) << 3) | (rotation << 1);
        }

        int[] getSourceTile(int destinationLocalX, int destinationLocalY) {
            int sourceLocalX;
            int sourceLocalY;
            switch (rotation) {
                case 1:
                    sourceLocalX = 7 - destinationLocalY;
                    sourceLocalY = destinationLocalX;
                    break;
                case 2:
                    sourceLocalX = 7 - destinationLocalX;
                    sourceLocalY = 7 - destinationLocalY;
                    break;
                case 3:
                    sourceLocalX = destinationLocalY;
                    sourceLocalY = 7 - destinationLocalX;
                    break;
                default:
                    sourceLocalX = destinationLocalX;
                    sourceLocalY = destinationLocalY;
                    break;
            }
            return new int[] {(sourceX & ~7) + sourceLocalX, (sourceY & ~7) + sourceLocalY};
        }
    }

    /** A chunk layout anchored at destination chunk coordinates. */
    public static final class Template {
        private final int destinationChunkX;
        private final int destinationChunkY;
        private final Chunk[][][] chunks;
        private final int chunkCountX;
        private final int chunkCountY;

        /**
         * @param destinationChunkX destination chunk coordinate for {@code chunks[0][0]}
         * @param destinationChunkY destination chunk coordinate for {@code chunks[0][0]}
         * @param chunks layout indexed as {@code chunks[x][y][plane]}; null entries are empty chunks
         */
        public Template(int destinationChunkX, int destinationChunkY, Chunk[][][] chunks) {
            Objects.requireNonNull(chunks, "chunks");
            if (chunks.length == 0 || chunks[0] == null || chunks[0].length == 0) {
                throw new IllegalArgumentException("Chunk layout must not be empty");
            }
            chunkCountX = chunks.length;
            chunkCountY = chunks[0].length;
            this.chunks = new Chunk[chunkCountX][chunkCountY][PLANE_COUNT];
            for (int x = 0; x < chunkCountX; x++) {
                if (chunks[x] == null || chunks[x].length != chunkCountY) {
                    throw new IllegalArgumentException("Chunk layout must be rectangular");
                }
                for (int y = 0; y < chunkCountY; y++) {
                    if (chunks[x][y] == null || chunks[x][y].length != PLANE_COUNT) {
                        throw new IllegalArgumentException("Each chunk position must have 4 planes");
                    }
                    System.arraycopy(chunks[x][y], 0, this.chunks[x][y], 0, PLANE_COUNT);
                }
            }
            this.destinationChunkX = destinationChunkX;
            this.destinationChunkY = destinationChunkY;
        }

        private Chunk getChunk(int destinationX, int destinationY, int plane) {
            int x = destinationX - destinationChunkX;
            int y = destinationY - destinationChunkY;
            if (x < 0 || x >= chunkCountX || y < 0 || y >= chunkCountY) {
                return null;
            }
            return chunks[x][y][plane];
        }

        private boolean containsTile(int x, int y) {
            int chunkX = (x >> 3) - destinationChunkX;
            int chunkY = (y >> 3) - destinationChunkY;
            return chunkX >= 0 && chunkX < chunkCountX && chunkY >= 0 && chunkY < chunkCountY;
        }

        private int getClipping(int x, int y, int plane) {
            if (plane < 0 || plane >= PLANE_COUNT) {
                return 0;
            }
            Chunk chunk = getChunk(x >> 3, y >> 3, plane);
            if (chunk == null) {
                return 0;
            }
            int[] sourceTile = chunk.getSourceTile(x & 7, y & 7);
            int clipping = Region.getClipping(sourceTile[0], sourceTile[1], chunk.sourcePlane);
            return rotateClipping(clipping, chunk.rotation);
        }

        private void validateSourceRegions() {
            for (Chunk[][] column : chunks) {
                for (Chunk[] position : column) {
                    for (Chunk chunk : position) {
                        if (chunk != null && !Region.hasRegionAt(chunk.sourceX, chunk.sourceY)) {
                            throw new IllegalArgumentException("No loaded source region at "
                                    + chunk.sourceX + ", " + chunk.sourceY);
                        }
                    }
                }
            }
        }
    }
}