import java.io.File;

import org.apache.commons.io.FileUtils;
/**
 * A class that loads & manages com.Ghreborn.model.entity.npc.NPC configurations.
 *
 * <p>An <code>com.Ghreborn.model.entity.npc.NPCDefinition</code> is a component of the com.Ghreborn.model.entity.npc.NPC configuration file
 * that defines several aspects of the com.Ghreborn.model.entity.npc.NPC (such as models, model colors, animations,
 * name, description, and combat level). We use these definitions both com.Ghreborn.model.entity.player.client and com.Ghreborn.server-
 * sided in order to display information on the com.Ghreborn.model.entity.player.client and pull data when necessary
 * com.Ghreborn.server-sided (i.e. - for combat formulas). </p>
 * @author Craze/Warren
 * @date Sep 20, 2015 5:13:47 PM

 */
public class NPCCacheDefinition {

    /**
     * Represents the total whole number integer of NPCs.
     */
    public static int NPC_TOTAL = 15000;
    private int combatLevel;

    /**
     * Returns a {@link NPCCacheDefinition} for the specified ID.
     * @param i	the id of the com.Ghreborn.model.entity.npc.NPC to get the definition for
     * @return	the definition
     */
    public static final NPCCacheDefinition forID(int i) {
        for(int j = 0; j < 20; j++)
            if(cache[j].type == (long)i)
                return cache[j];

        cacheIndex = (cacheIndex + 1) % 20;
        NPCCacheDefinition npcDef = cache[cacheIndex] = new NPCCacheDefinition();
        if(i < streamIndices.length)
            npcData.currentOffset = streamIndices[i];
        npcDef.type = i;
        if(i < totalNpcs)
            npcDef.readValues(npcData);
    switch(i){
        case 944:
            npcDef.combatLevel = 0;
            break;
    }
        return npcDef;
    }

    public VarBitDefinitions getVarbitDefinition() {
        return VarBitDefinitions.get(varbitId);
    }

    public VarpDefinitions getVarpDefinition() {
        return VarpDefinitions.get(varpIndex);
    }

    public int getMorphId(int[] currentSettings) {
        int configIndex = -1;
        if (varbitId != -1) {
            if (currentSettings == null || getVarbitDefinition() == null) {
                return -1;
            }
            configIndex = VarBitDefinitions.getBitValue(varbitId, currentSettings);
        } else if (varpIndex >= 0 && currentSettings != null && varpIndex < currentSettings.length) {
            configIndex = currentSettings[varpIndex];
        }
        return configs != null && configIndex >= 0 && configIndex < configs.length
                ? configs[configIndex] : -1;
    }

    public NPCCacheDefinition getOverride(int[] currentSettings) {
        int morphId = getMorphId(currentSettings);
        return morphId >= 0 && morphId < totalNpcs && cache != null && streamIndices != null && npcData != null
                ? forID(morphId) : null;
    }

    public static synchronized int getCombatLevelForID(int npcId) {
        if (npcId < 0 || cache == null || streamIndices == null || npcData == null
                || npcId >= streamIndices.length) {
            return 0;
        }
        return forID(npcId).getCombatLevel();
    }

    /**
     * Unpacks the com.Ghreborn.model.entity.npc.NPC configurations.
     */
    public static final void unpackConfig() {
        try {
            npcData = new stream(FileUtils.readFileToByteArray(new File("./Data/configs/npc.dat")));
            stream indexStream = new stream(FileUtils.readFileToByteArray(new File("./Data/configs/npc.idx")));
            totalNpcs = indexStream.readUnsignedWord();
            newTotalNpcs = 15505;
            streamIndices = new int[totalNpcs];
            int i = 2;
            for(int j = 0; j < totalNpcs; j++)
            {
                streamIndices[j] = i;
                i += indexStream.readUnsignedWord();
            }

            cache = new NPCCacheDefinition[20];
            for(int k = 0; k < 20; k++)
                cache[k] = new NPCCacheDefinition();
            System.out.println("Successfully loaded: " + totalNpcs + " NPC definitions.");
        } catch (Exception e) {
            System.err.println("An error has occurred whilst loading NPC definitions!");
            e.printStackTrace();
        }
    }

    /**
     * Reads opcode values from the {@link stream}.
     * @param str	the com.Ghreborn.util.stream
     */
    private final void readValues(stream str) {
        do
        {
            int opcode = str.readUnsignedByte();
            if(opcode == 0)
                return;
            if(opcode == 1)
            {
                int j = str.readUnsignedByte();
                for (int j1 = 0; j1 < j; j1++)
                    str.readUnsignedWord();
            } else
            if(opcode == 2)
                name = str.readString();
            else
            if(opcode == 3)
                examine = str.readString();
            else
            if(opcode == 12)
                boundDim = str.readSignedByte();
            else
            if(opcode == 13)
                standIndex = str.readUnsignedWord();
            else
            if(opcode == 14)
                walkIndex = str.readUnsignedWord();
            else
            if(opcode == 17)
            {
                walkIndex = str.readUnsignedWord();
                str.readUnsignedWord();
                str.readUnsignedWord();
                str.readUnsignedWord();
            } else if(opcode == 18){
                int runAnim = str.readUnsignedWord();
            } else
            if(opcode >= 30 && opcode < 40)
            {
                if(actions == null)
                    actions = new String[10];
                try {
                    actions[opcode - 30] = str.readString();
                    if(actions[opcode - 30].equalsIgnoreCase("hidden"))
                        actions[opcode - 30] = null;
                } catch(Exception e) { }
            } else
            if(opcode == 40)
            {
                int k = str.readSignedByte();
                for(int k1 = 0; k1 < k; k1++)
                {
                    str.readUnsignedWord();
                    str.readUnsignedWord();
                }
            } else
            if(opcode == 41)
            {
                int k = str.readSignedByte();
                for(int k1 = 0; k1 < k; k1++)
                {
                    str.readUnsignedWord();
                    str.readUnsignedWord();
                }
            } else if(opcode == 42){
                int headIcon = str.readUnsignedWord(); // Add to your field
            } else
            if(opcode == 60)
            {
                int l = str.readUnsignedByte();
                for (int l1 = 0; l1 < l; l1++)
                    str.readUnsignedWord();
            } else
            if(opcode == 90)
                str.readUnsignedWord();
            else
            if(opcode == 91)
                str.readUnsignedWord();
            else
            if(opcode == 92)
                str.readUnsignedWord();
            else
            if(opcode == 93) {
            } else
            if(opcode == 95)
               combatLevel =  str.readUnsignedWord();
            else
            if(opcode == 97)
                str.readUnsignedWord();
            else
            if(opcode == 98)
                str.readUnsignedWord();
            else
            if(opcode == 99) {
            } else
            if(opcode == 100)
                str.readSignedByte();
            else
            if(opcode == 101)
                str.readSignedByte();
            else
            if(opcode == 102)
                str.readUnsignedWord();
            else
            if(opcode == 103)
                str.readUnsignedWord();
            else
            if(opcode == 106)
            {
                varbitId = str.readUnsignedWord();
                if (varbitId == 65535) {
                    varbitId = -1;
                }
                varpIndex = str.readUnsignedWord();
                if (varpIndex == 65535) {
                    varpIndex = -1;
                }
                int childCount = str.readUnsignedByte();
                configs = new int[childCount + 1];
                for (int childIndex = 0; childIndex <= childCount; childIndex++) {
                    configs[childIndex] = str.readUnsignedWord();
                    if (configs[childIndex] == 65535) {
                        configs[childIndex] = -1;
                    }
                }
            } else
            if(opcode == 107) {

            }else
            if(opcode == 109) {

            }else
            if(opcode == 111) {

            }
        } while(true);
    }

    NPCCacheDefinition()
    {
        combatLevel = -1;
        boundDim = 1;
        type = -1L;
    }

    /**
     * Represents an array of {@link NPCCacheDefinition}s.
     */
    private static NPCCacheDefinition[] definitions = new NPCCacheDefinition[NPC_TOTAL];

    /**
     * Gets all definitions in the form of an array.
     * @return	definitions	the {@link NPCCacheDefinition} in array form
     */
    public static NPCCacheDefinition[] getDefinitions() {
        return definitions;
    }

    /**
     * Gets the com.Ghreborn.model.entity.npc.NPC's stand index.
     * @return
     */
    public int getStandIndex() {
        return standIndex;
    }

    /**
     * Gets the com.Ghreborn.model.entity.npc.NPC's walk index.
     * @return
     */
    public int getWalkIndex() {
        return walkIndex;
    }

    /**
     * Gets the size of the com.Ghreborn.model.entity.npc.NPC.
     * @return	size	the size of the com.Ghreborn.model.entity.npc.NPC
     */
    public int getSize() {
        return boundDim;
    }

    /**
     * Gets the name of the com.Ghreborn.model.entity.npc.NPC.
     * @return	name	the name of the com.Ghreborn.model.entity.npc.NPC.
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the examine string for the com.Ghreborn.model.entity.npc.NPC.
     * @return	examine	the examine string
     */
    public String getExamine() {
        return examine;
    }

    /**
     * Gets the health of the com.Ghreborn.model.entity.npc.NPC
     * @return	health	the com.Ghreborn.model.entity.npc.NPC's health
     */
    public int getHealth() {
        return health;
    }

    public int getCombatLevel() {
        return combatLevel;
    }

    private static int cacheIndex;
    private static stream npcData;
    public static int totalNpcs;
    public static int newTotalNpcs;
    private String name;
    public String actions[];
    public byte boundDim;
    private static int streamIndices[];
    public long type;
    public static NPCCacheDefinition cache[];
    private int standIndex;
    private int walkIndex;
    private int health;
    private int size = 1;
    private String examine;
    public int varbitId = -1;
    public int varpIndex = -1;
    public int[] configs;

}