package edu.saihs.skills08.a54th_compose

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel

class Weatherviewmodel(application: Application): AndroidViewModel(application){
    var page by mutableStateOf("home")

}