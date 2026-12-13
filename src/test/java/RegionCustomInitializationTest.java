import java.util.Arrays;

public final class RegionCustomInitializationTest {
    public static void main(String[] args) {
        testCustomRegionsAreRegisteredInOrderAndOnlyOnce();
        testCustomRegionSourceDestinationPairsAreParsed();
        testInvalidRegionIdIsRejected();
    }

    private static void testCustomRegionsAreRegisteredInOrderAndOnlyOnce() {
        int firstRegionId = 0x1234;
        int secondRegionId = 0x5678;

        Region.init(firstRegionId, secondRegionId, firstRegionId);

        if (!Arrays.equals(Region.getLoadedRegionIds(), new int[] {firstRegionId, secondRegionId})) {
            throw new AssertionError("Custom regions were not registered once in the requested order");
        }
        if (Region.get(firstRegionId) == null || Region.get(secondRegionId) == null) {
            throw new AssertionError("A custom region missing from map_index was not registered");
        }

        Region.init(secondRegionId, firstRegionId);
        if (!Arrays.equals(Region.getLoadedRegionIds(), new int[] {secondRegionId, firstRegionId})) {
            throw new AssertionError("Reinitializing custom regions did not apply the requested order");
        }
    }

    private static void testInvalidRegionIdIsRejected() {
        try {
            Region.init(0x10000);
            throw new AssertionError("An out-of-range custom region ID was accepted");
        } catch (IllegalArgumentException expected) {
            // Expected validation failure.
        }
    }

    private static void testCustomRegionSourceDestinationPairsAreParsed() {
        Region.CustomRegionConfiguration configuration = Region.parseCustomRegionConfiguration(Arrays.asList(
                "# source first, destination second",
                "12850, 12851",
                "12852"));
        if (!Arrays.equals(configuration.getRegionIds(), new int[] {12850, 12851, 12852})) {
            throw new AssertionError("Configured source and destination regions were not registered in order");
        }
        int[][] copies = configuration.getRegionCopies();
        if (copies.length != 1 || copies[0][0] != 12850 || copies[0][1] != 12851) {
            throw new AssertionError("Configured region pair did not preserve source,destination order");
        }
    }
}