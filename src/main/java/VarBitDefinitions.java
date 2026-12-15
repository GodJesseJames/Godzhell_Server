import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.PrintWriter;

public class VarBitDefinitions {

    public static final void unpackConfig() {
        try {
            stream = new stream(FileUtils.readFileToByteArray(new File("./Data/configs/varbit.dat")));
            totalvarbit = stream.readUnsignedWord();
            if (cache == null)
                cache = new VarBitDefinitions[totalvarbit];
            for(int j = 0; j < totalvarbit; j++)
            {
                if (cache[j] == null)
                    cache[j] = new VarBitDefinitions();
                cache[j].readValues(stream);
                if(cache[j].aBoolean651) {
                    VarpDefinitions.cache[cache[j].configID].aBoolean713 = true;
                }
            }
            if (stream.currentOffset != stream.buffer.length) {
                System.out.println("varbit load mismatch");
            }
           // dumpAll();
            System.out.println("Successfully loaded: " + totalvarbit + " Varbit definitions.");
        } catch (Exception e) {
            System.err.println("An error has occurred whilst loading Varbit definitions!");
            e.printStackTrace();
        }
    }
    public static void dumpAll() {
        try {
            File dir = new File("./Data/dumps");
            if (!dir.exists()) {
                dir.mkdirs();
            }

            PrintWriter out = new PrintWriter(new File(dir, "varbit_dump.txt"));

            out.println("=== VARBIT DUMP START ===");
            out.println("Total: " + (cache == null ? 0 : cache.length));
            out.println("");

            if (cache == null) {
                out.println("Cache not loaded.");
                out.close();
                return;
            }

            for (int i = 0; i < cache.length; i++) {
                VarBitDefinitions v = cache[i];
                if (v == null) continue;

                int base = v.configID;
                int start = v.lsb;
                int end = v.msb;

                out.println(
                        "varbit=" + i +
                                " base=" + base +
                                " startBit=" + start +
                                " endBit=" + end +
                                " range=" + (end - start)
                );
            }

            out.println("");
            out.println("=== VARBIT DUMP END ===");

            out.close();

            System.out.println("[VARBIT] Dump saved to Data/dumps/varbit_dump.txt");

        } catch (Exception e) {
            System.out.println("[VARBIT] Dump failed");
            e.printStackTrace();
        }
    }
    private void readValues(stream stream) {
        int opcode = stream.readUnsignedByte();
        if (opcode == 0) {
            return;
        }
        if (opcode == 1) {
            configID = stream.readUnsignedWord();
            lsb = stream.readUnsignedByte();
            msb = stream.readUnsignedByte();
        } else if(opcode == 10) {
            this.aString647 = stream.method415();
        } else if(opcode == 2) {
            this.aBoolean651 = true;
        } else if(opcode == 3) {
            this.anInt652 = (int) stream.method413();
        } else if(opcode == 4) {
            this.anInt653 = (int) stream.method413();
        }else {
            System.out.println("Invalid varbit opcode: " + opcode);
        }
    }
    private static VarBitDefinitions cache[];
    public int configID;
    public int lsb;
    public int msb;
    public String aString647;
    public boolean aBoolean651 = false;
    public int anInt652 = -1;
    public int anInt653;
    private static stream stream;
    public static int totalvarbit;
    private static int[] values;

    private static final int[] MASK_LOOKUP = new int[32];

    static {
        int i = 2;
        for (int i2 = 0; i2 < 32; i2++) {
            MASK_LOOKUP[i2] = i - 1;
            i <<= 1;
        }
        values = new int[2000];
    }
    public int getBaseVar() {
        return configID;
    }

    public int getStartBit() {
        return lsb;
    }

    public int getEndBit() {
        return msb;
    }

    public static VarBitDefinitions get(final int id) {
        if (cache == null || id < 0 || id >= cache.length || cache[id] == null) {
            return null;
        }
        return cache[id];
    }

    public static int getBitValue(final int id) {
        return getBitValue(id, values);
    }

    public static int getBitValue(final int id, final int[] currentSettings) {
        final VarBitDefinitions defs = get(id);
        if (defs == null || currentSettings == null || defs.configID < 0
                || defs.configID >= currentSettings.length || defs.lsb < 0 || defs.lsb > 31
                || defs.msb < defs.lsb
                || defs.msb > 32) {
            return 0;
        }
        int numberOfBits = defs.getEndBit() - defs.getStartBit();
        if (numberOfBits > 32) {
            return 0;
        }
        int mask = numberOfBits == 32 ? -1 : MASK_LOOKUP[numberOfBits];
        return (currentSettings[defs.getBaseVar()] >>> defs.getStartBit()) & mask;
    }
    public int setBit(final int id, int value) {
        if (id == -1) {
            return 0;
        }

        final VarBitDefinitions defs = VarBitDefinitions.get(id);
        if (defs == null) {
            return 0;
        }

        final int startBit = defs.getStartBit();
        final int endBit = defs.getEndBit();

        final int mask = MASK_LOOKUP[endBit - startBit];

        if (value < 0 || value > mask) {
            value = 0;
        }

        final int shiftedMask = mask << startBit;

        // Preserve all other configs stored in this varp.
        final int varpValue = (values[defs.getBaseVar()] & ~shiftedMask)
                | ((value << startBit) & shiftedMask);

        values[defs.getBaseVar()] = varpValue;

        return varpValue;
    }
}
