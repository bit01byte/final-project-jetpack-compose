package com.icareshop.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.icareshop.data.CartItem
import com.icareshop.data.Product
import com.icareshop.data.SampleData
import com.icareshop.data.User

class MainViewModel : ViewModel() {

    // User State
    private val _user = mutableStateOf(SampleData.sampleUser)
    val user: State<User> = _user

    // Products
    private val _products = mutableStateOf(SampleData.products)
    val products: State<List<Product>> = _products

    // Cart
    private val _cartItems = mutableStateListOf<CartItem>()
    val cartItems: List<CartItem> = _cartItems

    // Favorites
    private val _favoriteProducts = mutableStateListOf<Product>()
    val favoriteProducts: List<Product> = _favoriteProducts

    // Navigation State
    private val _isLoggedIn = mutableStateOf(false)
    val isLoggedIn: State<Boolean> = _isLoggedIn

    private val _showSplash = mutableStateOf(true)
    val showSplash: State<Boolean> = _showSplash

    // Cart count badge
    val cartItemCount: Int
        get() = _cartItems.sumOf { it.quantity }

    // Favorite count
    val favoriteCount: Int
        get() = _favoriteProducts.size

    // Cart total
    val cartTotal: Double
        get() = _cartItems.sumOf { it.product.price * it.quantity }

    init {
        // Initialize with some cart items for demo
        _cartItems.add(CartItem(SampleData.products[0], 1))
        _cartItems.add(CartItem(SampleData.products[1], 1))
        _cartItems.add(CartItem(SampleData.products[2], 1))
        _cartItems.add(CartItem(SampleData.products[3], 1))

        // Initialize with some favorites
        _favoriteProducts.add(SampleData.products[0])
        _favoriteProducts.add(SampleData.products[1])
        _favoriteProducts.add(SampleData.products[2])
        _favoriteProducts.add(SampleData.products[3])
    }

    // Splash
    fun hideSplash() {
        _showSplash.value = false
    }

    // Login
    fun login() {
        _isLoggedIn.value = true
    }

    fun logout() {
        _isLoggedIn.value = false
        _cartItems.clear()
        _favoriteProducts.clear()
    }

    // Cart Operations
    fun addToCart(product: Product, quantity: Int = 1) {
        val existingItem = _cartItems.find { it.product.id == product.id }
        if (existingItem != null) {
            val index = _cartItems.indexOf(existingItem)
            _cartItems[index] = existingItem.copy(quantity = existingItem.quantity + quantity)
        } else {
            _cartItems.add(CartItem(product, quantity))
        }
    }

    fun removeFromCart(productId: Int) {
        _cartItems.removeAll { it.product.id == productId }
    }

    fun updateCartQuantity(productId: Int, quantity: Int) {
        if (quantity <= 0) {
            removeFromCart(productId)
        } else {
            val index = _cartItems.indexOfFirst { it.product.id == productId }
            if (index >= 0) {
                _cartItems[index] = _cartItems[index].copy(quantity = quantity)
            }
        }
    }

    fun increaseCartQuantity(productId: Int) {
        val index = _cartItems.indexOfFirst { it.product.id == productId }
        if (index >= 0) {
            val item = _cartItems[index]
            _cartItems[index] = item.copy(quantity = item.quantity + 1)
        }
    }

    fun decreaseCartQuantity(productId: Int) {
        val index = _cartItems.indexOfFirst { it.product.id == productId }
        if (index >= 0) {
            val item = _cartItems[index]
            if (item.quantity > 1) {
                _cartItems[index] = item.copy(quantity = item.quantity - 1)
            } else {
                _cartItems.removeAt(index)
            }
        }
    }

    fun clearCart() {
        _cartItems.clear()
    }

    // Favorite Operations
    fun toggleFavorite(product: Product) {
        if (isFavorite(product.id)) {
            _favoriteProducts.removeAll { it.id == product.id }
        } else {
            _favoriteProducts.add(product)
        }
    }

    fun addToFavorites(product: Product) {
        if (!isFavorite(product.id)) {
            _favoriteProducts.add(product)
        }
    }

    fun removeFromFavorites(productId: Int) {
        _favoriteProducts.removeAll { it.id == productId }
    }

    fun isFavorite(productId: Int): Boolean {
        return _favoriteProducts.any { it.id == productId }
    }

    // User Operations
    fun updateUser(name: String, phone: String, email: String) {
        _user.value = _user.value.copy(
            name = name,
            phone = phone,
            email = email
        )
    }

    // Get product by ID
    fun getProductById(productId: Int): Product? {
        return _products.value.find { it.id == productId }
    }
}
