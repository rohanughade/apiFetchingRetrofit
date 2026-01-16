package com.rohan.api

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PostViewmodel(): ViewModel() {

    private var _posts = MutableStateFlow<List<Post>>(emptyList())
    val post: StateFlow<List<Post>> = _posts
    val apiService = Retrofit.apiService

    init {
        getPost()

    }


    fun getPost(){
        viewModelScope.launch {
          _posts.value=  apiService.getPost()
        }
    }


}