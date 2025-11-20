package com.example.mtsumarketplace.network

import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.storage.Storage
import io.github.jan.supabase.auth.providers.builtin.Email
object SupabaseApi {

    val client: SupabaseClient = createSupabaseClient(
        supabaseUrl = "https://hjtgpmbpjqysqlqoemir.supabase.co",
        supabaseKey = "sb_publishable_YcG-Yc2upBa5spydMB61Sw_Oi1OLVJU"
    ) {
        install(Auth)
        install(Postgrest)
        install(Storage)
    }
}
