package com.devshakil.mgi.ui.auth.model

import com.google.gson.annotations.SerializedName

data class LoginDT(
    @SerializedName("status" ) var status : String? = null,
    @SerializedName("data"   ) var data   : Data?   = Data()
){
    data class User (

        @SerializedName("id"           ) var id          : Int?     = null,
        @SerializedName("username"     ) var username    : String?  = null,
        @SerializedName("is_superuser" ) var isSuperuser : Boolean? = null,
        @SerializedName("is_staff"     ) var isStaff     : Boolean? = null,
        @SerializedName("is_active"    ) var isActive    : Boolean? = null,
        @SerializedName("first_name"   ) var firstName   : String?  = null,
        @SerializedName("email"        ) var email       : String?  = null,
        @SerializedName("date_joined"  ) var dateJoined  : String?  = null,
        @SerializedName("home_lat"     ) var homeLat     : Double?  = null,
        @SerializedName("home_long"    ) var homeLong    : Double?  = null,
        @SerializedName("home_address" ) var homeAddress : String?  = null

    )

    data class Data (

        @SerializedName("user"  ) var user  : User?   = User(),
        @SerializedName("token" ) var token : String? = null

    )
}
