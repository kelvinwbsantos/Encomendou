package com.kwbs.encomendou

import android.app.Application
import com.kwbs.encomendou.data.database.AppDatabase
import com.kwbs.encomendou.data.repository.EncomendaRepository

class EncomendouApplication : Application() {

    val database: AppDatabase by lazy { AppDatabase.getDatabase(this) }
    val repository: EncomendaRepository by lazy { EncomendaRepository(database.encomendaDao()) }
}
