package com.example.aiexpensecalculator.presentation.screens.home

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CurrencyRupee
import androidx.compose.material.icons.outlined.Fastfood
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.aiexpensecalculator.data.model.sms.SmsMessageData
import com.example.aiexpensecalculator.data.model.sms.TransactionData
import com.example.aiexpensecalculator.presentation.helper.MessagesHelper

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = hiltViewModel()
) {

    val hasSMSPermission by remember {  mutableStateOf(false) }
    val messagesUIState by viewModel.messagesState.collectAsStateWithLifecycle()

    val permissions = arrayOf(
        Manifest.permission.READ_SMS,
        Manifest.permission.RECEIVE_SMS
    )

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { result ->

        val granted = permissions.all {
            result[it] == true
        }

        if (granted){
            fetchSmsData()
        }

    }

    when(messagesUIState){
        is MessagesHelper.Error -> {

        }
        MessagesHelper.Loading -> {
            CircularProgressIndicator()
        }
        is MessagesHelper.Result -> {
            ShowHomeScreen(data = (messagesUIState as MessagesHelper.Result<List<TransactionData>>).data)
        }
    }


    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(MaterialTheme.colorScheme.background.value))
            .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Button(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            onClick = {
                launcher.launch(permissions)
            }
        ) {
            Text("Grant SMS Permission")
        }


        Button(
            onClick = {
                viewModel.getTransaction()
            }
        ) {
            Text("Read Existing SMS")
        }


    }

}

fun fetchSmsData(){

}

@Composable
fun ShowHomeScreen(
    modifier: Modifier = Modifier,
    data: List<TransactionData>
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(MaterialTheme.colorScheme.background.value))
            .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(
                imageVector = Icons.Outlined.CurrencyRupee,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )
            Text(
                text = "Expense Calculator",
                style = MaterialTheme.typography.bodyLarge
            )
            Spacer(modifier = Modifier.weight(1f))
            Icon(
                imageVector = Icons.Outlined.Settings,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.secondary
            )
        }
        TotalSpentCard()
        RecentTransactionList(data = data)
    }
}

@Composable
fun TotalSpentCard(modifier: Modifier = Modifier) {
    Column(modifier = Modifier
        .fillMaxWidth()
        .clip(RoundedCornerShape(20.dp))
        .background(Color(MaterialTheme.colorScheme.primary.value))
        .padding(16.dp)
    ){
        Text(
            text = "Total Spent",
            color = Color.LightGray,
            style = MaterialTheme.typography.labelMedium
        )
        Spacer(modifier = Modifier.width(15.dp))
        Text(
            text = "$ 122222",
            color = Color.White,
            style = MaterialTheme.typography.headlineLarge
        )
        Spacer(modifier = Modifier.width(20.dp))
        Text(
            text = "$112 vs last month",
            color = Color.White,
            style = MaterialTheme.typography.labelMedium
        )

    }
}

@Composable
fun RecentTransactionList(
    data: List<TransactionData>
) {
    Text(
        text = "Recent Transactions",
        color = Color.Black,
        style = MaterialTheme.typography.labelMedium
    )

    LazyColumn {
        items(data){ it ->
            TransactionItem(message = it)
            HorizontalDivider(
                thickness = 1.dp,
                color = Color.LightGray
            )
        }
    }

}

@Composable
fun TransactionItem(
    message: TransactionData)
{
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Icon(
            imageVector = Icons.Outlined.Fastfood,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.align(Alignment.CenterVertically)
        )
        Column {
            Text(
                text = message.sender,
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.width(5.dp))
            Text(
                text = message.date.toString(),
                style = MaterialTheme.typography.labelMedium
            )
            Spacer(modifier = Modifier.width(5.dp))
            Text(
                text = message.body,
                style = MaterialTheme.typography.labelMedium
            )
            Spacer(modifier = Modifier.width(5.dp))
        }
        Spacer(modifier = Modifier.weight(1f))
        Text(
            text = "-200",
            color = Color.Black,
            style = MaterialTheme.typography.labelMedium,
            modifier = Modifier.align(Alignment.CenterVertically)
        )

    }
}

//@Preview
//@Composable
//private fun homePrev() {
//    HomeScreen()
//}