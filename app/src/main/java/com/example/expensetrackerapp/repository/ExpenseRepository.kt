package com.example.expensetrackerapp.repository

import android.util.Log
import com.example.expensetrackerapp.model.Expenses
import com.example.expensetrackerapp.utils.Resource
import com.google.firebase.firestore.FirebaseFirestore
import javax.inject.Inject

class ExpenseRepository @Inject constructor(private val db: FirebaseFirestore) {


    fun deleteExpense(expenseId: String,onResult:(Resource)-> Unit)
    {
        db.collection("Expenses")
            .document(expenseId)
            .delete()
            .addOnSuccessListener {
                onResult(Resource.Success)
            }
            .addOnFailureListener {
                onResult(Resource.Failure(it.message.toString()))
            }
    }



    fun updateExpense(updates: Expenses,onResult: (Resource) -> Unit)
    {

        Log.d("Update","ID: ${updates.id}")
        Log.d("Update","$updates")
        db.collection("Expenses")
            .document(updates.id)
            .set(updates)
            .addOnSuccessListener {
                Log.d("Success","Update success")
                onResult(Resource.Success)
            }
            .addOnFailureListener {
                Log.d("Failure","Failure $it")
                onResult(Resource.Failure(it.message.toString()))
            }
    }
}