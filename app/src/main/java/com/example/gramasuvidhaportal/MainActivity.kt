package com.example.gramasuvidhaportal
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.gramasuvidhaportal.ui.theme.GRAMASUVIDHAPORTALTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GRAMASUVIDHAPORTALTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun MainScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Grama Suvidha Portal", modifier = Modifier.padding(bottom = 20.dp))

        Button(onClick = { 
            // TODO: startActivity(Intent(this, ComplaintActivity::class.java))
        }, modifier = Modifier.padding(8.dp)) {
            Text("Complaint")
        }

        Button(onClick = { 
            // TODO: startActivity(Intent(this, SchemeActivity::class.java))
        }, modifier = Modifier.padding(8.dp)) {
            Text("Scheme")
        }

        Button(onClick = { 
            // TODO: startActivity(Intent(this, OfficerActivity::class.java))
        }, modifier = Modifier.padding(8.dp)) {
            Text("Officer")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    GRAMASUVIDHAPORTALTheme {
        MainScreen()
    }
}
