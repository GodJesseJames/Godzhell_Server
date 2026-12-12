import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Brewing {

    private static final int BREW_ANIMATION = 832;
    private static final int SERVINGS_PER_BARREL = 8;

    private final BrewingVat[] vats = new BrewingVat[BrewingVatLocation.values().length];
    private final client player;

    public Brewing(client player) {
        this.player = player;
        for (int i = 0; i < vats.length; i++) {
            vats[i] = new BrewingVat();
        }
    }

    public void handleLogin() {
        doConfig();
        player.addTickable((container, player1) -> sequence());
    }

    public void sequence() {
        boolean changed = false;
        for (BrewingVat vat : vats) {
            if (vat != null && process(vat)) {
                changed = true;
            }
        }
        if (changed) {
            doConfig();
        }
    }

    private boolean process(BrewingVat vat) {
        if (vat.getState() != BrewingState.FERMENTING || vat.getBrewingType() == null) {
            return false;
        }
        long startedAt = vat.getBrewingTimer();
        if (startedAt <= 0) {
            vat.setBrewingTimer(System.currentTimeMillis());
            return false;
        }
        long elapsed = System.currentTimeMillis() - startedAt;
        if (elapsed < BrewingVat.BREWING_CYCLE) {
            return false;
        }

        vat.setFermentationStage(vat.getFermentationStage() + 1);
        if (vat.isFinished()) {
            vat.setBrewingTimer(-1);
            vat.setBarrelAmount(SERVINGS_PER_BARREL);
            vat.setState(BrewingState.READY_TO_DRAIN);
            player.addSkillXP(vat.getBrewingType().getXp(), player.playerCooking);
            player.sendMessage("Your " + vat.getBrewingType().getName() + " has finished brewing.");
        } else {
            vat.setBrewingTimer(System.currentTimeMillis());
        }
        return true;
    }

    public void regionChanged() {
        doConfig();
    }

    public boolean handleObjectClick(int objectId, int x, int y, int option) {
        BrewingVat vat = getVat(objectId, x, y);
        if (vat != null) {
            switch (vat.getState()) {
                case EMPTY:
                    player.sendMessage("The brewing vat is empty.");
                    break;
                case ADDING_INGREDIENTS:
                    showContents(vat);
                    break;
                case FERMENTING:
                    player.sendMessage("The brewing vat is currently fermenting.");
                    break;
                case MATURED:
                case READY_TO_DRAIN:
                case BARREL_FULL:
                    drain(vat);
                    break;
                default:
                    break;
            }
            doConfig();
            return true;
        }

        vat = getBarrel(objectId, x, y);
        if (vat != null) {
            if (vat.getState() == BrewingState.READY_TO_DRAIN || vat.getState() == BrewingState.BARREL_FULL) {
                drain(vat);
            } else {
                player.sendMessage("The barrel does not contain finished brew.");
            }
            doConfig();
            return true;
        }
        return false;
    }

    public boolean handleItemOnObject(int itemId, int objectId, int objectX, int objectY) {
        BrewingVat vat = getBarrel(objectId, objectX, objectY);
        if (vat != null) {
            if (itemId == BrewingConstants.BEER_GLASS) {
                drain(vat);
            } else {
                player.sendMessage("You need to use an empty beer glass on the barrel.");
            }
            doConfig();
            return true;
        }

        vat = getVatForItemOnObject(objectId, objectX, objectY);
        if (vat == null) {
            return false;
        }
        if (addIngredient(vat, itemId)) {
            doConfig();
        }
        return true;
    }

    public boolean handleItemOnBarrel(int itemId, int objectId, int objectX, int objectY) {
        return handleItemOnObject(itemId, objectId, objectX, objectY);
    }

    private boolean addIngredient(BrewingVat vat, int itemId) {
        if (vat.getState() == BrewingState.FERMENTING) {
            player.sendMessage("The brewing vat is currently fermenting.");
            return false;
        }
        if (vat.getState() == BrewingState.READY_TO_DRAIN || vat.getState() == BrewingState.BARREL_FULL) {
            player.sendMessage("The brewing vat is full of finished brew.");
            return false;
        }

        BrewingType type = vat.getBrewingType();
        if (type == null && itemId == BrewingConstants.BUCKET_OF_WATER) {
            return addWater(vat);
        }
        if (type == null) {
            type = BrewingType.forIngredient(itemId);
            if (type == null) {
                type = firstRecipeForIngredient(itemId);
            }
            if (type == null) {
                player.sendMessage("You can't put that in the brewing vat.");
                return false;
            }
            vat.setBrewingType(type);
        }

        int ingredientIndex = findIngredientIndex(type, vat, itemId);
        if (ingredientIndex < 0) {
            BrewingType alternative = BrewingType.forIngredient(itemId);
            if (alternative != null && alternative != type && canChangeRecipe(vat, alternative)) {
                type = alternative;
                vat.setBrewingType(type);
                ingredientIndex = findIngredientIndex(type, vat, itemId);
            }
        }
        if (ingredientIndex < 0) {
            player.sendMessage("You don't need any more of that ingredient.");
            return false;
        }

        BrewingType.Ingredient[] ingredients = type.getIngredients();
        if (ingredientIndex > 0 && vat.getIngredientAmount(0) < ingredients[0].getAmount()) {
            player.sendMessage("You need to add the water first.");
            return false;
        }
        if (itemId != BrewingConstants.BUCKET_OF_WATER
                && player.playerLevel[player.playerCooking] < type.getLevel()) {
            player.sendMessage("You need a Cooking level of " + type.getLevel() + " to make " + type.getName() + ".");
            return false;
        }
        if (!player.playerHasItem(itemId, 1)) {
            return false;
        }

        player.deleteItem(itemId, 1);
        if (itemId == BrewingConstants.BUCKET_OF_WATER || itemId == BrewingConstants.APPLE_MUSH) {
            player.addItem(ItemIDs.BUCKET, 1);
        } else if (itemId == BrewingConstants.ALE_YEAST) {
            player.addItem(ItemIDs.POT, 1);
        }
        player.startAnimation(BREW_ANIMATION);
        vat.addIngredientAmount(ingredientIndex, 1);
        vat.setHasStuff(true);
        vat.setState(BrewingState.ADDING_INGREDIENTS);

        boolean complete = true;
        for (int i = 0; i < ingredients.length; i++) {
            if (vat.getIngredientAmount(i) < ingredients[i].getAmount()) {
                complete = false;
                break;
            }
        }
        if (complete) {
            player.sendMessage("All ingredients have been added.");
            vat.startBrewing();
            player.sendMessage("The " + type.getName() + " begins fermenting.");
        } else {
            BrewingType.Ingredient required = ingredients[ingredientIndex];
            player.sendMessage("You add " + vat.getIngredientAmount(ingredientIndex) + "/"
                    + required.getAmount() + " " + player.getItemName(required.getId()).toLowerCase() + ".");
        }
        return true;
    }

    private boolean addWater(BrewingVat vat) {
        if (!player.playerHasItem(BrewingConstants.BUCKET_OF_WATER, 1)) {
            return false;
        }
        if (!vat.addWater()) {
            player.sendMessage("The brewing vat already has enough water.");
            return false;
        }
        player.deleteItem(BrewingConstants.BUCKET_OF_WATER, 1);
        player.addItem(ItemIDs.BUCKET, 1);
        player.startAnimation(BREW_ANIMATION);
        player.sendMessage("You add a bucket of water (" + vat.getWaterAmount() + "/"
                + BrewingConstants.WATER_AMOUNT + ").");
        return true;
    }

    private BrewingType firstRecipeForIngredient(int itemId) {
        for (BrewingType type : BrewingType.values()) {
            for (BrewingType.Ingredient ingredient : type.getIngredients()) {
                if (ingredient.getId() == itemId) {
                    return type;
                }
            }
        }
        return null;
    }

    private int findIngredientIndex(BrewingType type, BrewingVat vat, int itemId) {
        BrewingType.Ingredient[] ingredients = type.getIngredients();
        for (int i = 0; i < ingredients.length; i++) {
            if (ingredients[i].getId() == itemId && vat.getIngredientAmount(i) < ingredients[i].getAmount()) {
                return i;
            }
        }
        return -1;
    }

    private boolean canChangeRecipe(BrewingVat vat, BrewingType newType) {
        BrewingType oldType = vat.getBrewingType();
        if (oldType == null) {
            return true;
        }
        BrewingType.Ingredient[] oldIngredients = oldType.getIngredients();
        BrewingType.Ingredient[] newIngredients = newType.getIngredients();
        for (int i = 0; i < oldIngredients.length; i++) {
            int amount = vat.getIngredientAmount(i);
            if (amount > 0 && (i >= newIngredients.length
                    || oldIngredients[i].getId() != newIngredients[i].getId()
                    || amount > newIngredients[i].getAmount())) {
                return false;
            }
        }
        return true;
    }

    private void showContents(BrewingVat vat) {
        if (vat.getBrewingType() == null) {
            player.sendMessage(vat.getWaterAmount() > 0
                    ? "The vat contains " + vat.getWaterAmount() + " bucket(s) of water."
                    : "The brewing vat is empty.");
            return;
        }
        player.sendMessage("The vat contains " + vat.getBrewingType().getName() + ".");
        player.sendMessage("The ingredients are still being prepared.");
    }

    private void drain(BrewingVat vat) {
        if (vat.getState() != BrewingState.READY_TO_DRAIN && vat.getState() != BrewingState.BARREL_FULL) {
            player.sendMessage(vat.getState() == BrewingState.FERMENTING
                    ? "The brewing vat is currently fermenting."
                    : "The barrel does not contain finished brew.");
            return;
        }
        if (vat.getBrewingType() == null || vat.getBarrelAmount() <= 0) {
            player.sendMessage("The barrel is empty.");
            vat.reset();
            return;
        }
        if (!player.playerHasItem(BrewingConstants.BEER_GLASS, 1)) {
            player.sendMessage("You need an empty beer glass.");
            return;
        }

        int output = vat.getBrewingType().getOutput();
        player.deleteItem(BrewingConstants.BEER_GLASS, 1);
        player.addItem(output, 1);
        vat.setBarrelAmount(vat.getBarrelAmount() - 1);
        player.startAnimation(BREW_ANIMATION);
        player.sendMessage("You fill a beer glass with " + player.getItemName(output).toLowerCase() + ".");
        if (vat.getBarrelAmount() == 0) {
            player.sendMessage("The barrel is now empty.");
            vat.reset();
        } else {
            player.sendMessage(vat.getBarrelAmount() + " servings remain in the barrel.");
        }
    }

    private BrewingVat getVat(int objectId, int x, int y) {
        BrewingVatLocation location = BrewingVatLocation.forObject(objectId, x, y, player.heightLevel);
        return location == null ? null : vats[location.ordinal()];
    }

    private BrewingVat getVatForItemOnObject(int objectId, int x, int y) {
        BrewingVat vat = getVat(objectId, x, y);
        if (vat != null) {
            return vat;
        }
        BrewingVatLocation location = BrewingVatLocation.forObjectId(objectId);
        return location == null ? null : vats[location.ordinal()];
    }

    private BrewingVat getBarrel(int objectId, int x, int y) {
        for (BrewingVatLocation location : BrewingVatLocation.values()) {
            if (location.matchesBarrel(objectId, x, y, player.heightLevel)) {
                return vats[location.ordinal()];
            }
        }
        return null;
    }

    public void doConfig() {
        BrewingVatLocation closestLocation = null;
        int closestDistance = Integer.MAX_VALUE;
        int x = player.absX == -1 ? player.teleportToX : player.absX;
        int y = player.absY == -1 ? player.teleportToY : player.absY;
        for (BrewingVatLocation location : BrewingVatLocation.values()) {
            Position position = location.getPosition();
            int distance = Math.max(Math.abs(x - position.getX()), Math.abs(y - position.getY()));
            if (distance < closestDistance) {
                closestLocation = location;
                closestDistance = distance;
            }
        }
        if (closestLocation == null || closestDistance > 30) {
            return;
        }
        BrewingVat vat = vats[closestLocation.ordinal()];
        try {
            VarBitDefinitions varbit = VarBitDefinitions.get(closestLocation.getVarbitID());
            if (varbit != null) {
                player.sendConfig(varbit.configID, varbit.setBit(closestLocation.getVarbitID(), getConfigValue(vat)));
            }
        } catch (RuntimeException ignored) {
            // Varbit data may not be initialized during early login processing.
        }
    }

    private int getConfigValue(BrewingVat vat) {
        if (vat.getBrewingType() == null) {
            return vat.getWaterAmount() > 0 ? BrewingConstants.HAS_WATER : BrewingConstants.EMPTY;
        }
        if (vat.getState() == BrewingState.EMPTY) {
            return BrewingConstants.EMPTY;
        }
        int[] stages = vat.getBrewingType().getStages();
        switch (vat.getState()) {
            case ADDING_INGREDIENTS:
                return stages[0];
            case FERMENTING:
                return stages.length > 1 ? stages[1] : stages[0];
            case MATURED:
            case READY_TO_DRAIN:
            case BARREL_FULL:
                return stages.length > 2 ? stages[2] : stages[stages.length - 1];
            default:
                return BrewingConstants.EMPTY;
        }
    }

    public void clear() {
        for (BrewingVat vat : vats) {
            vat.reset();
        }
        doConfig();
    }

    private String getDirectory() {
        return "./Data/brewing/";
    }

    private String getFile() {
        String name = player.playerName == null ? "unknown" : player.playerName.replaceAll("[^A-Za-z0-9_-]", "_");
        return getDirectory() + name + ".txt";
    }

    public void save() {
        File directory = new File(getDirectory());
        if (!directory.exists() && !directory.mkdirs()) {
            return;
        }
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(getFile()))) {
            for (BrewingVatLocation location : BrewingVatLocation.values()) {
                BrewingVat vat = vats[location.ordinal()];
                writer.write("[VAT]");
                writer.newLine();
                writer.write("location=" + location.name());
                writer.newLine();
                writer.write("type=" + (vat.getBrewingType() == null ? "null" : vat.getBrewingType().name()));
                writer.newLine();
                writer.write("state=" + vat.getState().name());
                writer.newLine();
                writer.write("fermentationStage=" + vat.getFermentationStage());
                writer.newLine();
                writer.write("timer=" + vat.getBrewingTimer());
                writer.newLine();
                writer.write("barrelAmount=" + vat.getBarrelAmount());
                writer.newLine();
                writer.write("hasStuff=" + vat.hasStuff());
                writer.newLine();
                for (int i = 0; i < 10; i++) {
                    writer.write("ingredient" + i + "=" + vat.getIngredientAmount(i));
                    writer.newLine();
                }
                writer.write("END VAT");
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void load() {
        File file = new File(getFile());
        if (!file.exists()) {
            return;
        }
        BrewingVat currentVat = null;
        BrewingVatLocation currentLocation = null;
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.equals("[VAT]")) {
                    currentVat = new BrewingVat();
                    currentLocation = null;
                    continue;
                }
                if (line.equals("END VAT")) {
                    if (currentVat != null && currentLocation != null) {
                        vats[currentLocation.ordinal()] = currentVat;
                    }
                    currentVat = null;
                    currentLocation = null;
                    continue;
                }
                int separator = line.indexOf('=');
                if (separator < 0 || currentVat == null) {
                    continue;
                }
                String key = line.substring(0, separator).trim();
                String value = line.substring(separator + 1).trim();
                try {
                    if (key.equals("location")) {
                        currentLocation = BrewingVatLocation.valueOf(value);
                    } else if (key.equals("type") && !value.equals("null")) {
                        currentVat.setBrewingType(BrewingType.valueOf(value));
                    } else if (key.equals("state")) {
                        currentVat.setState(BrewingState.valueOf(value));
                    } else if (key.equals("fermentationStage")) {
                        currentVat.setFermentationStage(Integer.parseInt(value));
                    } else if (key.equals("timer") || key.equals("time")) {
                        currentVat.setBrewingTimer(Long.parseLong(value));
                    } else if (key.equals("barrelAmount")) {
                        currentVat.setBarrelAmount(Integer.parseInt(value));
                    } else if (key.equals("hasStuff")) {
                        currentVat.setHasStuff(Boolean.parseBoolean(value));
                    } else if (key.startsWith("ingredient")) {
                        int index = Integer.parseInt(key.substring("ingredient".length()));
                        currentVat.setIngredientAmount(index, Integer.parseInt(value));
                    } else if (key.equals("waterAmount")) {
                        currentVat.setIngredientAmount(0, Integer.parseInt(value));
                    } else if (key.equals("secondaryIngredientAmount")) {
                        currentVat.setIngredientAmount(1, Integer.parseInt(value));
                    } else if (key.equals("thirdIngredientAmount")) {
                        currentVat.setIngredientAmount(2, Integer.parseInt(value));
                    } else if (key.equals("yeastAmount")) {
                        currentVat.setIngredientAmount(3, Integer.parseInt(value));
                    }
                } catch (IllegalArgumentException ignored) {
                    // Skip malformed values without discarding other vat data.
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}