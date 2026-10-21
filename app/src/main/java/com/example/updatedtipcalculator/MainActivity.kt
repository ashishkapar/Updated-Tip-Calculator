package com.example.updatedtipcalculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.updatedtipcalculator.ui.theme.UpdatedTipCalculatorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UpdatedTipCalculatorTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AppUI(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun AppUI(modifier: Modifier = Modifier){
    AppUIVal(modifier)
}

@Composable
fun AppUIVal(modifier:Modifier = Modifier){

    var amountInput by remember { mutableStateOf("") }
    val amount = amountInput.toDoubleOrNull()?: 0.00
    var tipPercent by remember {mutableStateOf("")}

    var roundUp by remember {mutableStateOf(false)}
    val tip = tipAmount(amount,tipPercent.toDoubleOrNull()?:0.00, roundUp)

    Column (
        modifier = Modifier.verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.Top
    ){
        Text(
            text = "Tip Calculator",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            modifier = modifier
                .fillMaxWidth()
                .background(color = Color(0xFFFFD700)),
            lineHeight = 100.sp,
            textAlign = TextAlign.Center
        )

        Column(
            modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally

        ) {
            UserInputField(
                billLabel = R.string.tip_percent,
                tipLabel = R.string.tip_percent,

                billValue = amountInput,
                billOnValueChange = {amountInput=it},
                tipValue = tipPercent,
                tipOnValueChange = {tipPercent=it}
            )
            Spacer(
                modifier = Modifier.height(35.dp)
            )
            RoundTheTipRow(
                roundUp = roundUp,
                onRoundUpChanged = {roundUp=it},
                modifier = Modifier.padding(bottom = 32.dp)
            )
            Spacer(
                modifier = Modifier.height(20.dp)
            )
            Text(
                text = stringResource(R.string.tip_amount,"%.2f".format(tip)+"$"),
                fontSize = 40.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }

}

@Composable
fun UserInputField(
    @StringRes billLabel: Int,
    @StringRes tipLabel: Int,
    billValue: String,
    billOnValueChange: (String) -> Unit,
    tipValue:String,
    tipOnValueChange:(String) -> Unit,
    modifier:Modifier = Modifier,

    ){


    TextField(
        value = billValue,
        onValueChange = billOnValueChange,
        modifier = modifier,
        singleLine = true,
        keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Number, imeAction = ImeAction.Next),
        label = {Text(stringResource(billLabel))}
    )

    Spacer(modifier = modifier.height(40.dp))
    TextField(
        value = tipValue,
        onValueChange = tipOnValueChange,
        label = {
            Text(
                stringResource(tipLabel)
            )
        },
        singleLine = true,
        keyboardOptions = KeyboardOptions.Default.copy(
            keyboardType = KeyboardType.Number,
            imeAction = ImeAction.Done
            )
    )

}


@Composable
fun RoundTheTipRow(
    roundUp: Boolean,
    onRoundUpChanged: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.padding(horizontal = 50.dp).fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = stringResource(R.string.round_up))
        Switch(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentWidth(Alignment.End),
            checked = roundUp,
            onCheckedChange = onRoundUpChanged
        )
    }
}

private fun tipAmount(amount: Double, tipPercent:Double = 15.0,roundUp: Boolean): Double{
    val tip = tipPercent/100*amount
    if (roundUp){
        return kotlin.math.ceil(tip)
    }
    else{
        return tipPercent/100*amount
    }
}

