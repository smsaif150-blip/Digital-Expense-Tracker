package com.example.expensetrackerapp.Activites




import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.expensetrackerapp.R
import com.example.expensetrackerapp.model.Expenses
import com.example.expensetrackerapp.ui.theme.Blue_tined_white
import com.example.expensetrackerapp.ui.theme.Deep_blue
import com.example.expensetrackerapp.ui.theme.Gray_icon
import com.example.expensetrackerapp.ui.theme.Health_red
import com.example.expensetrackerapp.ui.theme.Navy_blue
import com.example.expensetrackerapp.ui.theme.Primary_blue
import com.example.expensetrackerapp.ui.theme.Pure_white
import com.example.expensetrackerapp.utils.HomeState
import com.example.expensetrackerapp.utils.Resource
import com.example.expensetrackerapp.viewmodel.ExpenseViewmodel
import com.example.expensetrackerapp.viewmodel.HomeViewmodel
import java.text.SimpleDateFormat
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExpenseScreen(navController: NavController,homeViewmodel: HomeViewmodel,expenseViewmodel: ExpenseViewmodel) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(Primary_blue),
                title = {
                    Text("All Expense",  fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Pure_white)
                },
                navigationIcon = {
                    IconButton(onClick = {
                        navController.popBackStack()
                    }) {
                        Icon(painter = painterResource(R.drawable.outline_arrow_back_24),null,
                            tint = Pure_white, modifier = Modifier.size(32.dp))
                    }
                }
            )
        }
    )
    {innerpadding->

        val homeState by homeViewmodel.homeState.collectAsState()
        val expenseState by expenseViewmodel.expenseState.collectAsState()
        val updateState by expenseViewmodel.updateState.collectAsState()
        val context = LocalContext.current
        var expenseList by remember {
            mutableStateOf(emptyList<Expenses>())
        }
        val datePickerState = rememberDatePickerState()

        LaunchedEffect(updateState) {
            when(updateState)
            {
                is Resource.Failure -> {
                    Toast.makeText(context,(updateState as Resource.Failure).message, Toast.LENGTH_SHORT).show()
                    expenseViewmodel.resetUpdateState()
                }
                Resource.Loading -> {

                }
                Resource.Success -> {
                    Toast.makeText(context,"Update successful", Toast.LENGTH_SHORT).show()
                    expenseViewmodel.resetUpdateState()
                }
                Resource.Test -> {

                }
            }
        }

        LaunchedEffect(homeState) {

            when(val state = homeState)
            {
                is HomeState.HomeFailure -> {}
                HomeState.HomeLoading -> {}
                is HomeState.HomeSuccess -> {
                    expenseList = state.data
                }
            }
        }


        val totalExpense = expenseList.sumOf {
            it.amount.toIntOrNull()?:0
        }

        LaunchedEffect(expenseState) {
            when(expenseState)
            {
                is Resource.Failure -> {
                    Toast.makeText(context,(expenseState as Resource.Failure).message, Toast.LENGTH_SHORT).show()
                    expenseViewmodel.resetExpenseState()
                }
                Resource.Success -> {
                    Toast.makeText(context,"Successfully deleted", Toast.LENGTH_SHORT).show()
                    expenseViewmodel.resetExpenseState()
                }
                Resource.Loading -> Unit
                Resource.Test -> Unit
            }
        }


        val Expenses =(homeState as? HomeState.HomeSuccess)?.data?:emptyList()
        Column(
            modifier = Modifier.fillMaxSize().background(Blue_tined_white).padding(innerpadding)
        ) {

            Spacer(modifier = Modifier.height(16.dp))
            Card(modifier = Modifier.fillMaxWidth().height(100.dp).padding(start = 16.dp, end = 16.dp,),
                    colors = CardDefaults.cardColors(Navy_blue),
                    elevation = CardDefaults.cardElevation(6.dp) ) {
                    
                    Column(Modifier.fillMaxSize().padding(start = 12.dp), verticalArrangement = Arrangement.Center) {
                        Text("November 2026", fontSize = 14.sp, color = Pure_white)
                        Spacer(modifier = Modifier.padding(vertical = 4.dp))
                        Text("৳ $totalExpense", fontSize = 24.sp, color = Pure_white)
                        Spacer(modifier = Modifier.padding(4.dp))
                        Text("Total Expense",fontSize = 12.sp, color = Pure_white)
                    }
                }

            Row(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically) {
                Text("Expense History", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.weight(1f))
                Icon(painter = painterResource(R.drawable.calendar),
                    contentDescription = null, tint = Deep_blue,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.padding(horizontal = 3.dp))
                Text("November 2026", fontSize = 14.sp, color = Deep_blue)
            }

            Box(modifier = Modifier.weight(1f))
            {
                val ExpenseGroup = Expenses.groupBy {it.date}
                    .toSortedMap(compareByDescending { date->
                        SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                            .parse(date)?.time?:0L
                    })


                LazyColumn(
                    modifier = Modifier.fillMaxSize()
                ) {
                    ExpenseGroup.forEach { (date,expenses)->

                        item {
                            Row(
                                modifier = Modifier.fillMaxWidth()
                                    .padding(horizontal = 16.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = date,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Deep_blue
                                )

                                Text(
                                    text = "${expenses.size} Expenses",
                                    fontSize = 12.sp,
                                    color = Deep_blue
                                    )

                            }
                        }

                        items(expenses)
                        {expense->

                            Card(
                                modifier = Modifier.fillMaxWidth().height(120.dp)
                                    .padding(horizontal = 12.dp, vertical = 3.dp),
                                colors = CardDefaults.cardColors(Pure_white)
                            ) {
                                    Column(modifier = Modifier.fillMaxSize()) {
                                        Row(modifier = Modifier.fillMaxWidth().
                                        height(80.dp).
                                        padding(12.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                        ) {
                                            Column(modifier = Modifier.weight(1f),
                                                verticalArrangement = Arrangement.Center) {
                                                Text(expense.title, fontSize = 16.sp, fontWeight = FontWeight.Bold,
                                                    color = Color.Black)
                                                Spacer(modifier = Modifier.padding(vertical = 4.dp))
                                                Text(expense.category, fontSize = 12.sp, color = Gray_icon)
                                            }
                                            Text(expense.amount, fontSize = 16.sp, fontWeight = FontWeight.Bold,
                                                color = Deep_blue)
                                        }

                                        Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp),
                                            horizontalArrangement = Arrangement.End) {

                                            Row(modifier = Modifier.clickable{

                                                expenseViewmodel.showUpdateDialog = true

                                                expenseViewmodel.title = expense.title
                                                expenseViewmodel.amount = expense.amount
                                                expenseViewmodel.category = expense.category
                                                expenseViewmodel.date = expense.date
                                                expenseViewmodel.note = expense.note
                                                expenseViewmodel.updates = expense
                                            },
                                                verticalAlignment = Alignment.CenterVertically) {

                                                Icon(imageVector = Icons.Default.Edit,
                                                    null,
                                                    modifier = Modifier.size(16.dp),
                                                    tint = Deep_blue)
                                                Spacer(modifier = Modifier.padding(horizontal = 2.dp))

                                                Text("Edit", color = Deep_blue)
                                            }

                                            Spacer(modifier = Modifier.padding(horizontal = 8.dp))

                                            Row(modifier = Modifier.clickable{
                                               // expenseViewmodel.deleteExpense(expense.id)
                                                expenseViewmodel.SelectedExpenseid = expense.id
                                                expenseViewmodel.showDeleteDialog = true
                                            },
                                                verticalAlignment = Alignment.CenterVertically) {
                                                Icon(imageVector = Icons.Default.Delete,
                                                    null,
                                                    modifier = Modifier.size(16.dp),
                                                    tint = Health_red)

                                                Text("Delete", color = Health_red)
                                            }

                                        }
                                    }
                            }
                        }
                    }
                }
            }


        }
        if (expenseViewmodel.showDeleteDialog)
        {
            AlertDialog(
                onDismissRequest = {
                    expenseViewmodel.showDeleteDialog = false
                },
                title = {
                    Text("Delete Expense")
                },
                confirmButton = {
                    TextButton(onClick = {
                        expenseViewmodel.showDeleteDialog = false
                        expenseViewmodel.SelectedExpenseid?.let {
                            expenseViewmodel.deleteExpense(it)
                        }
                    }) {
                        Text("Delete")
                    }
                },
                dismissButton = {
                    TextButton(onClick = {
                        expenseViewmodel.showDeleteDialog = false
                    }) {
                        Text("Cancel")
                    }
                }
            )
        }


        if (expenseViewmodel.showUpdateDialog)
        {
            AlertDialog(
                onDismissRequest = {
                    expenseViewmodel.showUpdateDialog = false
                },
                text = {
                    Column {
                        OutlinedTextField(
                            value = expenseViewmodel.title,
                            onValueChange = {
                                expenseViewmodel.title = it
                            },
                        )
                        Spacer(modifier = Modifier.height(3.dp))
                        OutlinedTextField(
                            value = expenseViewmodel.amount,
                            onValueChange = {
                                expenseViewmodel.amount = it
                            }
                        )
                        Spacer(modifier = Modifier.height(3.dp))


                        ExposedDropdownMenuBox(expanded = expenseViewmodel.expand,
                            onExpandedChange ={expenseViewmodel.toggleDropDown()}) {

                            OutlinedTextField(
                                value = expenseViewmodel.category,
                                onValueChange = {},
                                readOnly = true,
                                label = {Text(text = "Select category")},
                                modifier = Modifier.menuAnchor(),
                                trailingIcon = {
                                    ExposedDropdownMenuDefaults.TrailingIcon(expenseViewmodel.expand)
                                }
                            )

                            ExposedDropdownMenu(expanded = expenseViewmodel.expand,
                                onDismissRequest = {expenseViewmodel.onDismissDropdown()}) {

                                expenseViewmodel.options.forEach { option->
                                    DropdownMenuItem(text = {Text(text = option)},
                                        onClick = {
                                            expenseViewmodel.category = option
                                            expenseViewmodel.onDismissDropdown()
                                        })
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(3.dp))

                        Box()
                        {
                            OutlinedTextField(
                                value = expenseViewmodel.date,
                                onValueChange = {
                                    expenseViewmodel.date
                                }
                            )

                            Box(
                                modifier = Modifier.matchParentSize()
                                    .clickable{
                                        expenseViewmodel.showDatePicker = true
                                    }
                            )
                        }

                        Spacer(modifier = Modifier.height(3.dp))
                        OutlinedTextField(
                            value =  expenseViewmodel.note,
                            onValueChange = {
                                expenseViewmodel.note
                            },
                            placeholder = {
                                Text(text = "Empty note")
                            }
                        )
                    }
                },
                confirmButton = {
                    TextButton(onClick = {
                        expenseViewmodel.updates?.let { oldExpense->
                            val newExpense = oldExpense.copy(
                                title = expenseViewmodel.title,
                                amount = expenseViewmodel.amount,
                                category = expenseViewmodel.category,
                                date = expenseViewmodel.date,
                                note = expenseViewmodel.note
                            )
                            expenseViewmodel.updateExpense(newExpense)
                        }
                        expenseViewmodel.showUpdateDialog = false
                    }) {
                        Text("Update")
                    }
                },
                dismissButton = {
                    TextButton(onClick = {
                        expenseViewmodel.showUpdateDialog = false
                    }) {
                        Text(text = "Cancel")
                    }
                },
                title = {
                    Text("Update your Expense")
                }
            )
        }

        if (expenseViewmodel.showDatePicker)
        {
            DatePickerDialog(
                onDismissRequest = {
                    expenseViewmodel.showDatePicker = false
                },
                confirmButton = {
                    TextButton(onClick = {
                        expenseViewmodel.showDatePicker = false
                        datePickerState.selectedDateMillis?.let { millis->
                            expenseViewmodel.updateDate(millis)
                        }
                    }) {
                        Text(text = "Ok")
                    }
                },
                dismissButton = {
                  TextButton(onClick = {
                      expenseViewmodel.showDatePicker = false
                  }) {
                      Text("Cancel")
                  }
                }
            ) {
                DatePicker(state = datePickerState)
            }
        }
    }
}


//@Preview(showBackground = true)
//@Composable
//fun showExpenseScreen()
//{
//    val nav = rememberNavController()
//    ExpenseScreen(nav)
//}
