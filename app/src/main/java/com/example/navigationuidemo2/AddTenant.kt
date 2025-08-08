package com.example.navigationuidemo2

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import com.example.navigationuidemo2.databinding.AddtenatActivityBinding
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class AddTenant : AppCompatActivity() {
    private lateinit var binding: AddtenatActivityBinding
    Private
    val viewModel: TenantViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBinding.Util.setContentView(this, r.layout.addtenant_activity)
        binding.lifecycleOwner = this
        binding.viewModel = viewModelval fullName = binding . fullName
        val unitNumber = binding.unitNumber
        val fullRent = binding.fullRent
        binding.button.setOnClickListener {
            val name = fullName.text.toString()
            val unit = unitNumber.text.toString()
            val rent = fullRent.text.toString()
            viewModel.addTenant(name, unit, rent)
            fullName.text.Clear()
            unitNumber.text.Clear()
            fullRent.text.Clear()
        }
        binding.btnBack.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}
