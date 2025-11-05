package com.example.technologystore.Model

import android.os.Parcel
import android.os.Parcelable
import com.example.technologystore.Helper.Currency

class VoucherModel(var id: Int = 0,
                   var discount: Int = 0,
                   var minimum: Int = 0,
                   var isSelected: Boolean = false) : Parcelable {

    val title: String
        get() = "Giảm giá $discount%"

    val minimumText: String
        get() {
            if (minimum > 0) {
                return "Áp dụng cho đơn hàng tối thiểu " + Currency.formatToVndWithSymbol(minimum)
            }
            return "Áp dụng cho mọi đơn hàng"
        }

    constructor(parcel: Parcel) : this(
        parcel.readInt(),
        parcel.readInt(),
        parcel.readInt(),
        parcel.readByte() != 0.toByte()
    ) {
    }

    fun getCondition(amount: Double): String {
        if (minimum <= 0) return ""
        val condition = minimum - amount
        if (condition > 0) {
            return "Hãy mua thêm ${Currency.formatToVndWithSymbol(condition)} để nhận được khuyến mại này"
        }
        return ""
    }

    fun isVoucherEnable(amount: Double): Boolean {
        if (minimum <= 0) return true
        return minimum - amount <= 0
    }

    fun getPriceDiscount(amount: Int): Int {
        return (amount * discount) / 100
    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeInt(id)
        parcel.writeInt(discount)
        parcel.writeInt(minimum)
        parcel.writeByte(if (isSelected) 1 else 0)
    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<VoucherModel> {
        override fun createFromParcel(parcel: Parcel): VoucherModel {
            return VoucherModel(parcel)
        }

        override fun newArray(size: Int): Array<VoucherModel?> {
            return arrayOfNulls(size)
        }
    }
}