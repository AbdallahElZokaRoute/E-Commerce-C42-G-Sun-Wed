package com.route.data.models.auth

import android.content.Intent
import android.os.Parcel
import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize


data class AuthResponseModel(
    @field:SerializedName("message")  //               Gson
    val message: String? = null,
    @field:SerializedName("user")
    val remoteUser: UserModel? = null,
    @field:SerializedName("token")
    val token: String? = null
)

data class UserModel(
    val role: String? = null,
    val name: String? = null,
    val email: String? = null
)

@Parcelize
class Test : Parcelable {
    val role: String? = null

}


//fun greeting() {
//    val intent = Intent()
//    intent.putExtra("role1")
//}

//    Feature-based :-  Review Me , Eng/ AbdEl-Rahman

//                Token Expiration
