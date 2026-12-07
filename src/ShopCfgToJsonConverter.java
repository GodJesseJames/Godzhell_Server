import org.json.JSONArray;
import org.json.JSONObject;

import java.io.*;
import java.text.Normalizer;
import java.util.HashSet;

public class ShopCfgToJsonConverter {

    public static void convert(String cfgPath, String outputDir) {
        BufferedReader reader = null;

        try {
            reader = new BufferedReader(new FileReader(cfgPath));
            new File(outputDir).mkdirs();

            HashSet<String> usedNames = new HashSet<>();

            String line;

            while ((line = reader.readLine()) != null) {
                line = line.trim();

                if (line.isEmpty() || line.startsWith("//"))
                    continue;

                int spot = line.indexOf("=");
                if (spot == -1)
                    continue;

                String token = line.substring(0, spot).trim();
                String data = line.substring(spot + 1).trim();

                if (token.equals("shop")) {
                    data = data.replaceAll("\\t+", "\t");
                    String[] parts = data.split("\t");

                    int shopId = Integer.parseInt(parts[0]);
                    String rawName = stripColorTags(parts[1]).replace("_", " ");
                    int sellMod = Integer.parseInt(parts[2]);
                    int buyMod = Integer.parseInt(parts[3]);

                    String fileName = generateSafeFileName(rawName, usedNames);

                    JSONArray itemsArray = new JSONArray();

                    for (int i = 4; i < parts.length - 1; i += 2) {
                        int itemId = Integer.parseInt(parts[i]);
                        int amount = Integer.parseInt(parts[i + 1]);

                        JSONObject item = new JSONObject();
                        item.put("id", itemId);
                        item.put("amount", amount);

                        itemsArray.put(item);
                    }


                    JSONObject shop = new JSONObject();
                    shop.put("id", shopId);
                    shop.put("name", rawName);
                    shop.put("sellModifier", sellMod);
                    shop.put("buyModifier", buyMod);
                    shop.put("items", itemsArray);

                    File file = new File(outputDir, fileName + ".json");

                    try (FileWriter writer = new FileWriter(file)) {
                        writer.write(shop.toString(4));
                    }

                    System.out.println("Converted shop " + shopId + " -> " + file.getName());
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (reader != null)
                    reader.close();
            } catch (IOException ignored) {}
        }
    }
    private static String stripColorTags(String input) {
        return input.replaceAll("@[a-zA-Z]+@", "");
    }
    private static String generateSafeFileName(String name, HashSet<String> used) {
        String safe = name.toLowerCase();

        // Normalize unicode
        safe = Normalizer.normalize(safe, Normalizer.Form.NFD)
                .replaceAll("[^\\p{ASCII}]", "");

        // spaces → _
        safe = safe.replace(" ", "_");

        // remove unsafe chars
        safe = safe.replaceAll("[^a-z0-9_]", "");

        if (safe.isEmpty())
            safe = "shop";

        String finalName = safe;
        int counter = 1;

        while (used.contains(finalName)) {
            finalName = safe + "_" + counter;
            counter++;
        }

        used.add(finalName);
        return finalName;
    }
}