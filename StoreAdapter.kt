package com.example.foodorder.data.manager

import com.example.foodorder.data.model.Cart
import com.example.foodorder.data.model.CartItem
import com.example.foodorder.data.model.FoodItem

/**
 * 购物车管理单例类，全局维护当前购物车状态
 */
object CartManager {

    private val cart = Cart()
    private val listeners = mutableListOf<OnCartChangeListener>()

    interface OnCartChangeListener {
        fun onCartChanged(cart: Cart)
    }

    fun getCart(): Cart = cart

    fun addFood(foodItem: FoodItem) {
        cart.addFood(foodItem)
        notifyChanged()
    }

    fun decreaseFood(foodItemId: String) {
        cart.decreaseFood(foodItemId)
        notifyChanged()
    }

    fun removeFood(foodItemId: String) {
        cart.removeFood(foodItemId)
        notifyChanged()
    }

    fun clear() {
        cart.clear()
        notifyChanged()
    }

    fun getQuantity(foodItemId: String): Int = cart.getQuantity(foodItemId)

    fun addListener(listener: OnCartChangeListener) {
        if (!listeners.contains(listener)) listeners.add(listener)
    }

    fun removeListener(listener: OnCartChangeListener) {
        listeners.remove(listener)
    }

    private fun notifyChanged() {
        listeners.forEach { it.onCartChanged(cart) }
    }
}
