import java.io.BufferedReader
import java.io.FileNotFoundException
import java.io.FileReader
import java.io.IOException
import org.json.JSONObject
import java.io.File

class ShopHandler internal constructor() {
    init {
        for (i in 0 until MaxShops) {
            for (j in 0 until MaxShopItems) {
                ResetItem(i, j)
                ShopItemsSN[i][j] = 0 //Special resetting, only at begin !
            }
            ShopItemsStandard[i] = 0 //Special resetting, only at begin !
            ShopSModifier[i] = 0
            ShopBModifier[i] = 0
            ShopName[i] = ""
        }
        TotalShops = 0
        initItemMap()
        loadShops("./Data/json/shops/")
        //cloneShopsForIronman()
    }
    private fun cloneShopsForIronman() {
        for (i in 0 until MaxShops) {

            // 🔥 THIS LINE IS THE IMPORTANT ONE
            IronmanShopItemsStandard[i] = ShopItemsStandard[i]

            for (j in 0 until MaxShopItems) {
                IronmanShopItems[i][j] = ShopItems[i][j]
                IronmanShopItemsN[i][j] = ShopItemsN[i][j]

                IronmanShopItemsDelay[i][j] = ShopItemsDelay[i][j]
                IronmanShopItemsSN[i][j] = ShopItemsSN[i][j]
                ironmanShopItemsRestock[i][j] = shopItemsRestock[i][j]
            }
        }

        println("Ironman shops cloned (FULL state).")
    }
    private fun restockTimeItem(itemId: Int): Int {
        return when (itemId) {
            else -> 1000
        }
    }
    private fun processShops(
        items: Array<IntArray>,
        amounts: Array<LongArray>,
        delays: Array<IntArray>,
        restock: Array<LongArray>,
        standard: IntArray
    ): Boolean {

        var didUpdate = false

        for (i in 1..TotalShops) {
            for (j in 0 until MaxShopItems) {

                if (items[i][j] > 0) {

                    if (delays[i][j] >= MaxShowDelay) {

                        if (ShopStockRules.isStandardSlot(j, standard[i]) && amounts[i][j] <= ShopItemsSN[i][j]) {

                            if (amounts[i][j] < ShopItemsSN[i][j] &&
                                System.currentTimeMillis() - restock[i][j] > restockTimeItem(items[i][j])) {

                                amounts[i][j]++
                                delays[i][j] = 0
                                restock[i][j] = System.currentTimeMillis()
                                didUpdate = true
                            }

                        } else {
                            amounts[i][j]--
                            if (ShopStockRules.shouldClearItemId(j, standard[i], amounts[i][j])) {
                                items[i][j] = 0
                            }
                            delays[i][j] = 0
                            didUpdate = true
                        }
                    }

                    delays[i][j]++
                }
            }
        }

        return didUpdate
    }
    fun process() {
        shopTickCounter++

        if (shopTickCounter >= SHOP_REFRESH_TICKS) {
            refreshAllShops()
            shopTickCounter = 0
        }
        val normalUpdate = processShops(
            ShopItems,
            ShopItemsN,
            ShopItemsDelay,
            shopItemsRestock,
            ShopItemsStandard
        )

        val ironmanUpdate = processShops(
            IronmanShopItems,
            IronmanShopItemsN,
            IronmanShopItemsDelay,
            ironmanShopItemsRestock,
            IronmanShopItemsStandard
        )

        if (normalUpdate || ironmanUpdate) {
            for (k in 1 until PlayerHandler.maxPlayers) {
                val p = PlayerHandler.players[k] ?: continue

                if (p.IsShopping) {
                    p.UpdateShop = true
                }
            }
        }
    }
    private fun refreshShop(shopId: Int) {
        // We don't want to remove items that should be kept in stock
        for (j in ShopItemsStandard[shopId] until MaxShopItems) {
            if (ShopItemsN[shopId][j] <= 0) {
                ResetItem(shopId, j)
                val next = j + 1
                if (next < MaxShopItems && ShopItemsN[shopId][next] > 0) {
                    ShopItems[shopId][j] = ShopItems[shopId][next]
                    ShopItemsN[shopId][j] = ShopItemsN[shopId][next]
                    ShopItemsDelay[shopId][j] = ShopItemsDelay[shopId][next]
                    ResetItem(shopId, next)
                }
            }
        }
    }
    private fun DiscountItem(ShopID: Int, ArrayID: Int) {
        ShopItemsN[ShopID][ArrayID] = ShopItemsN[ShopID][ArrayID] - 1L
        if (ShopItemsN[ShopID][ArrayID] <= 0) {
            ShopItemsN[ShopID][ArrayID] = 0
            ResetItem(ShopID, ArrayID)
        }
    }

    fun ResetItem(ShopID: Int, ArrayID: Int) {
        ShopItems[ShopID][ArrayID] = 0
        ShopItemsN[ShopID][ArrayID] = 0
        ShopItemsDelay[ShopID][ArrayID] = 0
    }

    private fun loadShops(folderPath: String): Boolean {

        try {
            val folder = File(folderPath)

            if (!folder.exists()) {
                misc.println("$folderPath not found.")
                return false
            }

            val files = folder.listFiles { f -> f.extension == "json" } ?: return false

            for (file in files) {

                val json = JSONObject(file.readText())

                val shopId = json.getInt("id")

                val name = json.getString("name")
                val sellMod = json.getInt("sellModifier")
                val buyMod = json.getInt("buyModifier")

                ShopName[shopId] = name
                ShopSModifier[shopId] = sellMod
                ShopBModifier[shopId] = buyMod

                val items = json.getJSONArray("items")

                var standardCount = 0

                for (i in 0 until items.length()) {

                    val obj = items.getJSONObject(i)

                    val itemId = when {

                        obj.has("id") -> resolveItem(obj.get("id"))

                        obj.has("name") -> resolveItem(obj.get("name"))

                        else -> throw RuntimeException("Item must have 'id' or 'name' in shop $shopId")
                    }

                    val amount = obj.getLong("amount")

                    ShopItems[shopId][i] = itemId + 1
                    ShopItemsN[shopId][i] = amount
                    ShopItemsSN[shopId][i] = amount

                    standardCount++
                }

                ShopItemsStandard[shopId] = standardCount
                TotalShops++
            }

            println("Loaded $TotalShops shops from JSON.")
            return true

        } catch (e: Exception) {
            e.printStackTrace()
            return false
        }
    }
    private fun resolveItem(value: Any): Int {
        return when (value) {

            is Int -> value

            is String -> {
                val clean = value.trim()

                clean.toIntOrNull()?.let { return it }

                itemNameMap[clean.lowercase()]
                    ?: throw RuntimeException("Invalid item id/name: $value")
            }

            else -> throw RuntimeException("Unsupported item type: $value")
        }
    }
    fun refreshAllShops() {
        for (i in 1..TotalShops) {
            refreshShop(i)
        }

        for (k in 1 until PlayerHandler.maxPlayers) {
            val p = PlayerHandler.players[k] ?: continue

            if (p.IsShopping) {
                p.UpdateShop = true
            }
        }
    }
    fun getItemAmount(shopId: Int): Int {
        var itemCount = 0
        for (i in ShopItems[shopId]) {
            val id = ShopItems[shopId][i]
            if (id > 0) {
                itemCount += ShopItems.size
            }
        }
        return itemCount
    }
    companion object {

        var MaxShops = 500 //1 more because we don't use [0] !

        @JvmField
        var MaxShopItems = 1500 //1 more because we don't use [0] !
        var MaxInShopItems = 60
        var MaxShowDelay = 10
        var TotalShops = 0

        @JvmField
        var ShopItems = Array(MaxShops) { IntArray(MaxShopItems) }

        @JvmField
        var ShopItemsN = Array(MaxShops) { LongArray(MaxShopItems) }

        @JvmField
        var IronmanShopItems = Array(MaxShops) { IntArray(MaxShopItems) }

        @JvmField
        var IronmanShopItemsDelay = Array(MaxShops) { IntArray(MaxShopItems) }

        var IronmanShopItemsSN = Array(MaxShops) { LongArray(MaxShopItems) }

        var ironmanShopItemsRestock = Array(MaxShops) { LongArray(MaxShopItems) }

        @JvmField
        var IronmanShopItemsN = Array(MaxShops) { LongArray(MaxShopItems) }

        @JvmField
        var ShopItemsDelay = Array(MaxShops) { IntArray(MaxShopItems) }
        var ShopItemsSN = Array(MaxShops) { LongArray(MaxShopItems) }

        @JvmField
        var ShopItemsStandard = IntArray(MaxShops)

        @JvmField
        var IronmanShopItemsStandard = IntArray(MaxShops)

        @JvmField
        var ShopName = arrayOfNulls<String>(MaxShops)

        @JvmField
        var ShopSModifier = IntArray(MaxShops)
        var lastShopRefresh = System.currentTimeMillis()
        var shopTickCounter = 0
        val SHOP_REFRESH_TICKS = 50 // 30 seconds at 600ms tick
        @JvmField
        var ShopBModifier = IntArray(MaxShops)
        var shopItemsRestock = Array<LongArray>(MaxShops) {
            LongArray(
                MaxShopItems
            )
        }
        private val itemNameMap: MutableMap<String, Int> = HashMap()

        fun initItemMap() {
            itemNameMap.clear()

            val fields = ItemIDs::class.java.declaredFields

            for (field in fields) {
                if (!java.lang.reflect.Modifier.isStatic(field.modifiers)) continue
                if (!java.lang.reflect.Modifier.isFinal(field.modifiers)) continue

                field.isAccessible = true

                itemNameMap[field.name.lowercase()] = field.getInt(null)
            }
        }
    }
}

