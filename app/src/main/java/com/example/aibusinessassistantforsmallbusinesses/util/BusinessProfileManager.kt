package com.example.aibusinessassistantforsmallbusinesses.util

import android.content.Context
import android.content.SharedPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class BusinessProfile(
    val businessName: String = "PARCHXA Small Business Workspace",
    val ownerName: String = "Business Owner",
    val email: String = "owner@parchxabusiness.com",
    val currencySymbol: String = "$",
    val address: String = "100 Main Street, Suite 400"
)

object BusinessProfileManager {
    private const val PREFS_NAME = "parchxa_business_profile_prefs"
    private const val KEY_BUSINESS_NAME = "key_business_name"
    private const val KEY_OWNER_NAME = "key_owner_name"
    private const val KEY_EMAIL = "key_email"
    private const val KEY_CURRENCY = "key_currency"
    private const val KEY_ADDRESS = "key_address"

    private var prefs: SharedPreferences? = null
    private val _profile = MutableStateFlow(BusinessProfile())
    val profile: StateFlow<BusinessProfile> = _profile.asStateFlow()

    fun init(context: Context) {
        if (prefs == null) {
            prefs = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            loadProfile()
        }
    }

    private fun loadProfile() {
        prefs?.let { p ->
            val loaded = BusinessProfile(
                businessName = p.getString(KEY_BUSINESS_NAME, "PARCHXA Small Business Workspace") ?: "PARCHXA Small Business Workspace",
                ownerName = p.getString(KEY_OWNER_NAME, "Business Owner") ?: "Business Owner",
                email = p.getString(KEY_EMAIL, "owner@parchxabusiness.com") ?: "owner@parchxabusiness.com",
                currencySymbol = p.getString(KEY_CURRENCY, "$") ?: "$",
                address = p.getString(KEY_ADDRESS, "100 Main Street, Suite 400") ?: "100 Main Street, Suite 400"
            )
            _profile.value = loaded
        }
    }

    fun saveProfile(newProfile: BusinessProfile) {
        prefs?.edit()?.apply {
            putString(KEY_BUSINESS_NAME, newProfile.businessName)
            putString(KEY_OWNER_NAME, newProfile.ownerName)
            putString(KEY_EMAIL, newProfile.email)
            putString(KEY_CURRENCY, newProfile.currencySymbol)
            putString(KEY_ADDRESS, newProfile.address)
            apply()
        }
        _profile.value = newProfile
    }
}
