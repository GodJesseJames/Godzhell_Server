import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

public final class TrainInstanceManager {
    private static final int SOURCE_REGION_ID = 12441;
    private static final int TRAIN_ENTRY_X = 3117;
    private static final int TRAIN_ENTRY_Y = 9849;
    private static final Map<String, TrainInstance> INSTANCES = new HashMap<>();

    private TrainInstanceManager() {
    }

    static void createOrEnter(client owner) {
        String ownerKey = normalizeName(owner.playerName);
        if (ownerKey == null) {
            owner.sendMessage("You need a valid player name to create a train instance.");
            return;
        }

        synchronized (INSTANCES) {
            cleanupInactiveInstances();
            TrainInstance instance = INSTANCES.get(ownerKey);
            if (instance == null) {
                try {
                    instance = new TrainInstance(Region2.copyRegion(SOURCE_REGION_ID));
                    INSTANCES.put(ownerKey, instance);
                } catch (IllegalArgumentException | IllegalStateException e) {
                    owner.sendMessage("Could not create the train instance: " + e.getMessage());
                    return;
                }
            }
            enterInstance(owner, instance);
            owner.sendMessage("Your train instance is ready. Friends can join using your player name.");
        }
    }

    static void joinInstance(client player, String ownerName) {
        String ownerKey = normalizeName(ownerName);
        if (ownerKey == null) {
            player.sendMessage("Enter the name of a player with an active train instance.");
            return;
        }

        synchronized (INSTANCES) {
            cleanupInactiveInstances();
            TrainInstance instance = INSTANCES.get(ownerKey);
            if (instance == null) {
                player.sendMessage(ownerName.trim() + " does not have an active train instance.");
                return;
            }

            try {
                enterInstance(player, instance);
                player.sendMessage("You joined " + ownerName.trim() + "'s train instance.");
            } catch (IllegalStateException e) {
                INSTANCES.remove(ownerKey);
                player.sendMessage("That train instance is no longer available.");
            }
        }
    }

    static void cleanupInactiveInstances() {
        synchronized (INSTANCES) {
            Iterator<Map.Entry<String, TrainInstance>> iterator = INSTANCES.entrySet().iterator();
            while (iterator.hasNext()) {
                TrainInstance instance = iterator.next().getValue();
                if (Region2.releaseRegion(instance.region)) {
                    iterator.remove();
                }
            }
        }
    }

    private static void enterInstance(client player, TrainInstance instance) {
        int destinationX = instance.region.getBoundary().getMinimumX()
                + TRAIN_ENTRY_X - RegionHelper.getRegionBaseX(SOURCE_REGION_ID);
        int destinationY = instance.region.getBoundary().getMinimumY()
                + TRAIN_ENTRY_Y - RegionHelper.getRegionBaseY(SOURCE_REGION_ID);
        Region2.enterRegion(player, instance.region);
        player.teleportToX = destinationX;
        player.teleportToY = destinationY;
        player.heightLevel = 0;
    }

    private static String normalizeName(String name) {
        if (name == null) {
            return null;
        }
        String normalized = name.trim().toLowerCase(Locale.ROOT);
        return normalized.isEmpty() ? null : normalized;
    }

    private static final class TrainInstance {
        private final Region2.AllocatedRegion region;

        private TrainInstance(Region2.AllocatedRegion region) {
            this.region = region;
        }
    }
}