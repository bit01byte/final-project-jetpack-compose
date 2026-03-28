package com.icareshop.data

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Product(
    val id: Int,
    val name: String,
    val brand: String,
    val price: Double,
    val originalPrice: Double? = null,
    val imageUrl: String,
    val rating: Float = 4.5f,
    val orders: Int = 50,
    val description: String = "",
    val soldCount: Int = 0,
    val discount: Int? = null
) : Parcelable

@Parcelize
data class CartItem(
    val product: Product,
    var quantity: Int = 1
) : Parcelable

@Parcelize
data class Category(
    val id: Int,
    val name: String,
    val imageUrl: String
) : Parcelable

@Parcelize
data class User(
    val id: Int = 1,
    var name: String = "",
    var phone: String = "",
    var email: String = "",
    val avatarUrl: String = ""
) : Parcelable

// Sample Data
object SampleData {
    val products = listOf(
        Product(
            id = 1,
            name = "Device Laser Hair Removal",
            brand = "Qmele",
            price = 18.0,
            originalPrice = 20.0,
            imageUrl = "https://images.unsplash.com/photo-1522338242992-e1a54906a8da?w=400",
            rating = 4.8f,
            orders = 70,
            soldCount = 70,
            discount = 10,
            description = "1. Applicable: 100-240V working voltage, suitable for all the countries in the world.\n\n2. Painless: Adjustable optimal energy level according to the skin tolerance. Providing the gentle treatment painlessly and easily, without hurting the skin. The LED light clear shows the energy level.\n\n3. Fast and big treatment area: wavelength >510um,3 cm 2: spot size not too big or neither too small for any body curve."
        ),
        Product(
            id = 2,
            name = "Device Laser Hair Removal",
            brand = "Qmele",
            price = 10.0,
            originalPrice = 15.0,
            imageUrl = "https://images.unsplash.com/photo-1571781926291-c477ebfd024b?w=400",
            rating = 4.5f,
            orders = 50,
            soldCount = 50,
            discount = 33,
            description = "Professional laser hair removal device for home use. Safe and effective."
        ),
        Product(
            id = 3,
            name = "Makeup Brush Set",
            brand = "BeautyPro",
            price = 25.0,
            originalPrice = 50.0,
            imageUrl = "https://images.unsplash.com/photo-1512496015851-a90fb38ba796?w=400",
            rating = 4.9f,
            orders = 120,
            soldCount = 120,
            discount = 50,
            description = "Complete makeup brush set with 15 professional brushes."
        ),
        Product(
            id = 4,
            name = "Makeup Brush Collection",
            brand = "Glamour",
            price = 30.0,
            originalPrice = 45.0,
            imageUrl = "https://images.unsplash.com/photo-1596462502278-27bfdc403348?w=400",
            rating = 4.7f,
            orders = 85,
            soldCount = 85,
            discount = 33,
            description = "Premium makeup brushes with soft bristles."
        ),
        Product(
            id = 5,
            name = "Lipsticks Set",
            brand = "LuxeBeauty",
            price = 10.0,
            originalPrice = 15.0,
            imageUrl = "https://images.unsplash.com/photo-1586495777744-4413f21062fa?w=400",
            rating = 4.6f,
            orders = 200,
            soldCount = 200,
            discount = 33,
            description = "Beautiful set of 5 matte lipsticks in various shades."
        ),
        Product(
            id = 6,
            name = "Beauty Blender Sponge",
            brand = "MakeupPro",
            price = 8.0,
            originalPrice = 12.0,
            imageUrl = "https://images.unsplash.com/photo-1629198688000-71f23e745b6e?w=400",
            rating = 4.8f,
            orders = 300,
            soldCount = 300,
            discount = 33,
            description = "Professional makeup sponge for flawless application."
        ),
        Product(
            id = 7,
            name = "Hair Dryer Pro",
            brand = "StyleMax",
            price = 45.0,
            originalPrice = 60.0,
            imageUrl = "https://images.unsplash.com/photo-1522338140262-f46f5913618a?w=400",
            rating = 4.5f,
            orders = 45,
            soldCount = 45,
            discount = 25,
            description = "Professional salon-quality hair dryer with multiple heat settings."
        ),
        Product(
            id = 8,
            name = "Hair Straightener",
            brand = "StyleMax",
            price = 35.0,
            originalPrice = 50.0,
            imageUrl = "https://images.unsplash.com/photo-1527799820374-dcf8d9d4a388?w=400",
            rating = 4.4f,
            orders = 60,
            soldCount = 60,
            discount = 30,
            description = "Ceramic hair straightener for smooth, shiny hair."
        )
    )

    val categories = listOf(
        Category(
            id = 1,
            name = "Skin creams",
            imageUrl = "https://images.unsplash.com/photo-1556228720-195a672e8a03?w=400"
        ),
        Category(
            id = 2,
            name = "Nail products",
            imageUrl = "https://images.unsplash.com/photo-1604654894610-df63bc536371?w=400"
        ),
        Category(
            id = 3,
            name = "Perfume",
            imageUrl = "https://images.unsplash.com/photo-1541643600914-78b084683601?w=400"
        ),
        Category(
            id = 4,
            name = "Skin care Tools",
            imageUrl = "https://images.unsplash.com/file-1715714113747-b8b0561c490eimage?w=400"
        ),
        Category(
            id = 5,
            name = "Makeup",
            imageUrl = "https://images.unsplash.com/photo-1512496015851-a90fb38ba796?w=400"
        ),
        Category(
            id = 6,
            name = "Hair care tools",
            imageUrl = "https://images.unsplash.com/photo-1522338140262-f46f5913618a?w=400"
        ),
        Category(
            id = 7,
            name = "Oral care",
            imageUrl = "https://images.unsplash.com/photo-1609840113564-ab4aba4956c4?w=400"
        ),
        Category(
            id = 8,
            name = "Shampoo",
            imageUrl = "https://images.unsplash.com/photo-1556228578-0d85b1a4d571?w=400"
        )
    )

    val sampleUser = User(
        id = 1,
        name = "هشام بكر أبوشعبان",
        phone = "+970 565591804",
        email = "hesham.b.a.sh@gmail.com",
        avatarUrl = "https://plus.unsplash.com/premium_photo-1723485678328-b24fe9182982?q=80&w=400"
    )
}
