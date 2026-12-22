package ke.kipngetich.payments

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val MpesaGreen = Color(0xFF087B50)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { PaymentScreen() } }
    }
}

@Composable
fun PaymentScreen() {
    var amount by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var showInstructions by remember { mutableStateOf(false) }
    val validPhone = Regex("^(07|01)\\d{8}$").matches(phone.filterNot { it.isWhitespace() })
    val validAmount = amount.toLongOrNull()?.let { it in 1..250000 } == true
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp)) {
        Surface(color = MpesaGreen, shape = RoundedCornerShape(20.dp), modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(22.dp)) {
                Text("K", color = MpesaGreen, fontSize = 22.sp, fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 10.dp))
                Text("Kipngetich Koskei", color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.Bold)
                Text("Simple, convenient payment instructions", color = Color.White)
                Text("M-PESA · KENYA", color = Color.White, modifier = Modifier.padding(top = 12.dp))
            }
        }
        Spacer(Modifier.height(24.dp))
        Text("Make a payment", fontSize = 25.sp, fontWeight = FontWeight.Bold)
        Text("Enter the amount and your Safaricom number.", color = Color.Gray)
        Spacer(Modifier.height(18.dp))
        OutlinedTextField(value = amount, onValueChange = { amount = it; showInstructions = false },
            label = { Text("Amount (KES)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(value = phone, onValueChange = { phone = it; showInstructions = false },
            label = { Text("Safaricom number (07XXXXXXXX / 01XXXXXXXX)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone), modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(18.dp))
        Button(onClick = { showInstructions = true }, enabled = validAmount && validPhone,
            colors = ButtonDefaults.buttonColors(containerColor = MpesaGreen),
            modifier = Modifier.fillMaxWidth().height(52.dp)) { Text("CONTINUE") }
        if (showInstructions) {
            Spacer(Modifier.height(18.dp))
            Card(colors = CardDefaults.cardColors(containerColor = Color(0xFFEDF8F2))) {
                Column(Modifier.padding(16.dp)) {
                    Text("Payment instructions", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Text("Recipient number: [ADD VERIFIED RECEIVING NUMBER]")
                    Text("Amount: KES $amount")
                    Text("Open the official M-PESA menu → Send Money. Confirm the recipient number and amount before sending.")
                    Spacer(Modifier.height(8.dp))
                    Text("DEMO ONLY: no payment has been initiated or verified. Never share your M-PESA PIN.", color = Color(0xFF815200))
                }
            }
        }
        Spacer(Modifier.height(18.dp))
        Text("This prototype does not collect PINs or process payments.", color = Color.Gray, fontSize = 12.sp)
    }
}
