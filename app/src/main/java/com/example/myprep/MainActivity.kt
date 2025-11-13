package com.example.myprep

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.example.myprep.databinding.ActivityMainBinding
import retrofit2.Call
import retrofit2.Response
import retrofit2.Callback

class MainActivity : AppCompatActivity() {
    //https://dummyjson.com/users
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
       getData()

    }
    private fun getData() {
        RetrofitInstance.apiInterface.getData()
            .enqueue(object : Callback<responseDataClass?> {
                override fun onResponse(
                    call: Call<responseDataClass?>,
                    response: Response<responseDataClass?>
                ) {
                    if(response.isSuccessful){
                        val userList = response.body()?.users
                        if(!userList.isNullOrEmpty()){
                            val user = userList[0]
                            Glide.with(this@MainActivity).load(user.image).into(binding.userImg);
                            binding.firstName.text = user.firstName
                            binding.gender.text = user.gender
                            binding.email.text = user.email
                        }
                    }
                    else {
                        Toast.makeText(this@MainActivity, "Response not successful", Toast.LENGTH_SHORT).show()
                    }
                }

                override fun onFailure(call: Call<responseDataClass?>, t: Throwable) {
                    Toast.makeText(this@MainActivity, "Error", Toast.LENGTH_SHORT).show()
                }
            })
    }

}