public class ConvertShops {
    public static void main(String[] args) {
        ShopCfgToJsonConverter.convert(
                "./Data/CFG/shops.cfg",
                "./Data/json/shops/"
        );
    }
}
