package edu.saihs.skills08.a54th_compose

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModel
import edu.saihs.skills08.a54th_compose.ui.theme._54th_composeTheme

class MainActivity : ComponentActivity() {
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            _54th_composeTheme {
                val viewmodel: Weatherviewmodel by viewModels()
                mainpage(viewmodel)
            }
        }
    }
}
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun mainpage(viewModel: Weatherviewmodel){
    Box(modifier = Modifier.fillMaxSize()){
        when(viewModel.page){
            "home"->home(viewModel)
            "country"->countrylist(viewModel)
            "map"->map(viewModel)
        }
    }
}