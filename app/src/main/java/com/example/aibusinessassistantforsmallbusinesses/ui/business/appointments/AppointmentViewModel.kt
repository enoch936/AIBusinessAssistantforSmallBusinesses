package com.example.aibusinessassistantforsmallbusinesses.ui.business.appointments

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.aibusinessassistantforsmallbusinesses.data.local.ParchxaDatabase
import com.example.aibusinessassistantforsmallbusinesses.data.local.entity.AppointmentEntity
import com.example.aibusinessassistantforsmallbusinesses.data.local.entity.AppointmentStatus
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.UUID

@OptIn(ExperimentalCoroutinesApi::class)
class AppointmentViewModel(application: Application) : AndroidViewModel(application) {

    private val appointmentDao = ParchxaDatabase.getDatabase(application).appointmentDao()

    val selectedStatusFilter = MutableStateFlow<AppointmentStatus?>(null)

    val appointments: StateFlow<List<AppointmentEntity>>

    init {
        appointments = selectedStatusFilter
            .flatMapLatest { status ->
                if (status == null) {
                    appointmentDao.getAllAppointments()
                } else {
                    appointmentDao.getAllAppointments().map { list -> list.filter { it.status == status } }
                }
            }
            .flowOn(Dispatchers.IO)
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.Eagerly,
                initialValue = emptyList()
            )
    }

    fun updateStatus(appointment: AppointmentEntity, newStatus: AppointmentStatus) {
        viewModelScope.launch(Dispatchers.IO) {
            appointmentDao.insertAppointment(appointment.copy(status = newStatus))
        }
    }

    fun deleteAppointment(appointment: AppointmentEntity) {
        viewModelScope.launch(Dispatchers.IO) {
            appointmentDao.deleteAppointment(appointment)
        }
    }

    fun addAppointment(
        customerName: String,
        serviceName: String,
        date: String,
        time: String,
        notes: String
    ) {
        viewModelScope.launch(Dispatchers.IO) {
            val appointment = AppointmentEntity(
                id = "app-" + UUID.randomUUID().toString().take(8),
                customerId = "cust-gen",
                customerName = customerName,
                serviceName = serviceName,
                date = date,
                time = time,
                notes = notes,
                status = AppointmentStatus.SCHEDULED
            )
            appointmentDao.insertAppointment(appointment)
        }
    }
}
