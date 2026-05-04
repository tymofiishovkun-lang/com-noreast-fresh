package com.noreast.fresh.data.repository

import com.noreast.fresh.data.model.Product
import com.noreast.fresh.data.model.ProductCategory
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class ProductRepository {
    private val products: List<Product> = listOf(
        Product(1, "Organic Broccoli 400g", "Fresh organic broccoli heads, rich in vitamins and minerals. Sourced from certified local farms. Perfect for roasting, steaming, or stir-frying.", ProductCategory.VEGETABLES_FRUITS, 1.49, "https://images.unsplash.com/photo-1459411621453-7b03977f4bfc?w=600"),
        Product(2, "Sweet Strawberries 300g", "Ripe, juicy strawberries bursting with natural sweetness. Great for desserts, smoothies, or eating fresh.", ProductCategory.VEGETABLES_FRUITS, 2.29, "https://images.unsplash.com/photo-1464965911861-746a04b4bca6?w=600"),
        Product(3, "Red Bell Peppers (3-pack)", "Bright, firm red bell peppers packed with vitamin C. Ideal for salads, stir-fries, and roasting.", ProductCategory.VEGETABLES_FRUITS, 1.79, "https://images.unsplash.com/photo-1563565375-f3fdfdbefa83?w=600"),
        Product(4, "Ripe Avocados (2-pack)", "Creamy, perfectly ripe Hass avocados. Ideal for guacamole, toast toppings, or salads.", ProductCategory.VEGETABLES_FRUITS, 2.99, "https://images.unsplash.com/photo-1523049673857-eb18f1d7b578?w=600"),
        Product(5, "Fresh Orange Juice 1L", "Freshly squeezed orange juice with no additives or preservatives. A vibrant start to your morning.", ProductCategory.BEVERAGES, 2.79, "https://images.unsplash.com/photo-1621506289937-a8e4df240d0b?w=600"),
        Product(6, "Sparkling Mineral Water 1.5L", "Crisp sparkling mineral water from a natural source. Refreshing with a gentle effervescence.", ProductCategory.BEVERAGES, 1.19, "https://images.unsplash.com/photo-1548839140-29a749e1cf4d?w=600"),
        Product(7, "Cold Brew Coffee 330ml", "Smooth, rich cold brew coffee concentrate. Low acidity, naturally sweet, and ready to drink over ice.", ProductCategory.BEVERAGES, 2.49, "https://images.unsplash.com/photo-1461023058943-07fcbe16d735?w=600"),
        Product(8, "Whole Milk 2L", "Full-fat fresh whole milk from British dairy farms. Creamy and nutritious for everyday use.", ProductCategory.DAIRY, 1.69, "https://images.unsplash.com/photo-1550583724-b2692b85b150?w=600"),
        Product(9, "Greek Yogurt 500g", "Thick and creamy Greek yogurt with high protein content. Perfect with honey, granola, or fresh fruit.", ProductCategory.DAIRY, 1.99, "https://images.unsplash.com/photo-1571212515416-fef01fc43637?w=600"),
        Product(10, "Mature Cheddar 200g", "A bold, tangy mature cheddar cheese aged to perfection. Excellent for sandwiches, cooking, or a cheeseboard.", ProductCategory.DAIRY, 2.49, "https://images.unsplash.com/photo-1486297678162-eb2a19b0a32d?w=600"),
        Product(11, "Sourdough Loaf 800g", "Artisan sourdough bread with a crisp crust and chewy crumb. Made using a traditional long fermentation process.", ProductCategory.BAKERY_SNACKS, 2.99, "https://images.unsplash.com/photo-1509440159596-0249088772ff?w=600"),
        Product(12, "Dark Chocolate Granola 400g", "Crunchy oat granola with dark chocolate chips and toasted nuts. Great with milk or yogurt.", ProductCategory.BAKERY_SNACKS, 3.49, "https://images.unsplash.com/photo-1517093157656-b9eccef91cb1?w=600"),
    )

    fun observeById(id: Int): Flow<Product?> {
        val item = products.find { it.id == id }
        return flowOf(item)
    }

    fun getById(id: Int): Product? {
        return products.find { it.id == id }
    }

    fun observeAll(): Flow<List<Product>> {
        return flowOf(products)
    }

    suspend fun getAll(): List<Product> = products
}
