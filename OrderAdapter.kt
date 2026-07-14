package com.example.foodorder.data.manager

import android.content.Context
import android.content.SharedPreferences
import com.example.foodorder.data.model.AddressItem
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

/**
 * 地址管理单例类，统一维护用户收货地址的增删查改
 */
class AddressManager private constructor(context: Context) {

    private val prefs: SharedPreferences =
        context.applicationContext.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
    private val gson = Gson()
    private val addresses = mutableListOf<AddressItem>()

    companion object {
        private const val PREF_NAME = "food_order_address"
        private const val KEY_ADDRESSES = "addresses"

        @Volatile
        private var instance: AddressManager? = null

        fun getInstance(context: Context): AddressManager {
            return instance ?: synchronized(this) {
                instance ?: AddressManager(context).also { instance = it }
            }
        }
    }

    init {
        loadAddresses()
        ensureDefaultAddress()
    }

    /**
     * 获取全部地址
     */
    fun getAllAddresses(): List<AddressItem> = addresses.toList()

    /**
     * 获取默认地址
     */
    fun getDefaultAddress(): AddressItem? = addresses.find { it.isDefault }

    /**
     * 根据 ID 获取地址
     */
    fun getAddressById(id: String): AddressItem? = addresses.find { it.id == id }

    /**
     * 新增或更新地址
     */
    fun saveAddress(address: AddressItem) {
        if (address.isDefault) {
            addresses.forEach { it.isDefault = false }
        }
        val index = addresses.indexOfFirst { it.id == address.id }
        if (index >= 0) {
            addresses[index] = address
        } else {
            addresses.add(address)
        }
        ensureDefaultAddress()
        persistAddresses()
    }

    /**
     * 删除地址
     */
    fun deleteAddress(id: String) {
        addresses.removeAll { it.id == id }
        ensureDefaultAddress()
        persistAddresses()
    }

    /**
     * 设置默认地址
     */
    fun setDefaultAddress(id: String) {
        addresses.forEach { it.isDefault = (it.id == id) }
        persistAddresses()
    }

    private fun ensureDefaultAddress() {
        if (addresses.isEmpty()) return
        if (addresses.none { it.isDefault }) {
            addresses.first().isDefault = true
        }
    }

    private fun loadAddresses() {
        val json = prefs.getString(KEY_ADDRESSES, null)
        addresses.clear()
        if (!json.isNullOrEmpty()) {
            val type = object : TypeToken<List<AddressItem>>() {}.type
            try {
                addresses.addAll(gson.fromJson<List<AddressItem>>(json, type) ?: emptyList())
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    private fun persistAddresses() {
        val type = object : TypeToken<List<AddressItem>>() {}.type
        prefs.edit().putString(KEY_ADDRESSES, gson.toJson(addresses, type)).apply()
    }
}
