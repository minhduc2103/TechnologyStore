package com.example.technologystore.Helper

import android.content.Context
import com.example.technologystore.Model.ItemsModel


class ManagmentCart(val context: Context) {

    private val tinyDB = TinyDB(context)

    fun insertItem(item: ItemsModel) {
        val listFood = getListCart()
        val index = listFood.indexOfFirst { it.title == item.title }

        if (item.numberInCart <= 0) {
            item.numberInCart = 1
        }

        if (index != -1) {
            listFood[index].numberInCart += item.numberInCart
        } else {
            listFood.add(item)
        }

        tinyDB.putListObject("CartList", listFood)
    }


    fun getListCart(): ArrayList<ItemsModel> {
        return tinyDB.getListObject("CartList") ?: arrayListOf()
    }

    fun minusItem(listFood: ArrayList<ItemsModel>, position: Int, listener: ChangeNumberItemsListener) {
        val current = listFood[position].numberInCart

        if (current <= 1) {
            return
        }

        listFood[position].numberInCart = current - 1

        tinyDB.putListObject("CartList", listFood)
        listener.onChanged()
    }

    fun plusItem(listFood: ArrayList<ItemsModel>, position: Int, listener: ChangeNumberItemsListener) {
        listFood[position].numberInCart++
        tinyDB.putListObject("CartList", listFood)
        listener.onChanged()
    }

    fun getTotalFee(): Double {
        val listFood = getListCart()
        var fee = 0.0
        for (item in listFood) {
            fee += item.price * item.numberInCart
        }
        return fee
    }

    fun getTotalItemCount(): Int {
        val listFood = getListCart()
        return listFood.size
    }
}