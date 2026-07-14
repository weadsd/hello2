package com.example.foodorder.data.api

import android.content.Context
import com.example.foodorder.data.model.FoodItem
import com.example.foodorder.data.model.Store
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

/**
 * 单例数据客户端，负责从本地 assets 加载模拟数据并解析
 */
class ApiClient private constructor(private val context: Context) {

    private val gson = Gson()
    private var stores: List<Store> = emptyList()

    companion object {
        @Volatile
        private var instance: ApiClient? = null

        fun getInstance(context: Context): ApiClient {
            return instance ?: synchronized(this) {
                instance ?: ApiClient(context.applicationContext).also { instance = it }
            }
        }
    }

    /**
     * 加载所有餐厅数据，首次调用时从 assets 读取
     */
    fun loadStores(): List<Store> {
        if (stores.isNotEmpty()) return stores
        val json = readAssetFile("stores.json")
        val type = object : TypeToken<List<Store>>() {}.type
        stores = try {
            gson.fromJson(json, type) ?: emptyList()
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
        return stores
    }

    /**
     * 获取全部餐厅
     */
    fun getStores(): List<Store> = loadStores()

    /**
     * 根据 ID 获取餐厅
     */
    fun getStoreById(storeId: String): Store? {
        return loadStores().find { it.id == storeId }
    }

    /**
     * 根据 ID 获取菜品
     */
    fun getFoodById(foodId: String): FoodItem? {
        loadStores().forEach { store ->
            store.menu.find { it.id == foodId }?.let { return it }
        }
        return null
    }

    /**
     * 搜索餐厅或菜品
     */
    fun search(keyword: String): Pair<List<Store>, List<FoodItem>> {
        val key = keyword.trim()
        if (key.isEmpty()) return Pair(getStores(), emptyList())
        val matchedStores = getStores().filter {
            it.name.contains(key, ignoreCase = true) || it.tags.any { tag -> tag.contains(key, ignoreCase = true) }
        }
        val matchedFoods = getStores().flatMap { it.menu }.filter {
            it.name.contains(key, ignoreCase = true) || it.category.contains(key, ignoreCase = true)
        }
        return Pair(matchedStores, matchedFoods)
    }

    private fun readAssetFile(fileName: String): String {
        return context.assets.open(fileName).bufferedReader().use { it.readText() }
    }
}
