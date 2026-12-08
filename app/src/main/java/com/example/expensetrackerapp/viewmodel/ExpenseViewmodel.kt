package com.example.expensetrackerapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.expensetrackerapp.model.Expenses
import com.example.expensetrackerapp.repository.ExpenseRepository
import com.example.expensetrackerapp.utils.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class ExpenseViewmodel @Inject constructor(private val repository: ExpenseRepository): ViewModel() {

    private val _expenseState = MutableStateFlow<Resource>(Resource.Test)
    val expenseState: StateFlow<Resource> = _expenseState
    var updates by mutableStateOf<Expenses?>(null)

    private val _updateState = MutableStateFlow<Resource>(Resource.Test)
    val updateState: StateFlow<Resource> = _updateState
    var SelectedExpenseid by mutableStateOf<String?>(null)
    var showDeleteDialog by mutableStateOf(false)
    var showUpdateDialog by mutableStateOf(false)
    var title by mutableStateOf("")
    var amount by mutableStateOf("")
    var category by mutableStateOf("")
    var date by mutableStateOf("")
    var note by mutableStateOf("")

    fun deleteExpense(expenseId: String)
    {
        repository.deleteExpense(expenseId) {result->
            _expenseState.value = result
        }
    }

    fun updateExpense(updates: Expenses)
    {
        repository.updateExpense(updates){result->
            _updateState.value = result
        }
    }

    fun resetUpdateState()
    {
        _updateState.value = Resource.Test
    }

    fun resetExpenseState()
    {
        _expenseState.value = Resource.Test
    }
}