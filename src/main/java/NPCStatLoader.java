
import com.teamgames.lib.gson.Gson;
import com.teamgames.lib.gson.TypeToken;

import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class NPCStatLoader {

    // The NPCStats class (only stats, no HP, no extra fields)
    public static class NPCStats {
        public int id;
        public String name;
        public int attack;
        public int strength;
        public int defense;
        public int ranged;
        public int magic;
        public int prayer;
        public int maxHit;
        public int attackSpeed;
        public int rangedDefense;
        public int magicDefense;

        // Default constructor for JSON parsing
        public NPCStats() {
            attackSpeed = 4;
        }

        @Override
        public String toString() {
            return name + " (ID: " + id + ") - MaxHit: " + maxHit + ", Attack: " + attack;
        }
    }

    private volatile Map<Integer, NPCStats> npcStatsMap = Collections.emptyMap();

    public void loadFromFile(String path) {
        Gson gson = new Gson();
        try (FileReader reader = new FileReader(path)) {
            Type listType = new TypeToken<List<NPCStats>>() {}.getType();
            List<NPCStats> npcList = gson.fromJson(reader, listType);
            replaceStats(npcList);
        } catch (IOException | RuntimeException e) {
            System.err.println("Unable to load NPC stats from " + path + ": " + e.getMessage());
        }
    }

    public void loadFromJson(String json) {
        Gson gson = new Gson();
        Type listType = new TypeToken<List<NPCStats>>() {}.getType();
        List<NPCStats> npcList = gson.fromJson(json, listType);
        if (npcList == null) {
            throw new IllegalArgumentException("NPC stats JSON must be an array");
        }
        replaceStats(npcList);
    }

    private void replaceStats(List<NPCStats> npcList) {
        if (npcList == null) {
            throw new IllegalArgumentException("NPC stats JSON must be an array");
        }

        Map<Integer, NPCStats> loadedStats = new HashMap<>();
        for (NPCStats stats : npcList) {
            if (stats != null && stats.attackSpeed == 0) {
                stats.attackSpeed = 4;
            }
            if (stats == null || stats.id < 0 || stats.attack < 0 || stats.strength < 0
                    || stats.defense < 0 || stats.ranged < 0 || stats.magic < 0
                    || stats.prayer < 0 || stats.maxHit < 0 || stats.attackSpeed < 1
                    || stats.rangedDefense < 0 || stats.magicDefense < 0) {
                System.err.println("Skipping invalid NPC stat entry.");
                continue;
            }
            loadedStats.put(stats.id, stats);
        }

        npcStatsMap = Collections.unmodifiableMap(loadedStats);
        System.out.println("Loaded " + loadedStats.size() + " NPC stats.");
    }

    public void init() {
        String jsonPath = "./Data/json/npc_stats.json";
        loadFromFile(jsonPath);
    }

    public NPCStats getStats(int npcId) {
        return npcStatsMap.get(npcId);
    }
}
