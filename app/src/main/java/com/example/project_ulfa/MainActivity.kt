package com.example.project_ulfa
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.EditText
import android.widget.Button
import android.widget.Toast
import android.content.Intent
import com.example.sqlliteconnection.UserDatabaseHelper


class MainActivity : AppCompatActivity() {


    lateinit var dbhelper : UserDatabaseHelper


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        dbhelper = UserDatabaseHelper(this)

        val etUsername = findViewById<EditText>(R.id.anme)
        val etPassword = findViewById<EditText>(R.id.pass)
        val btnlogin = findViewById<Button>(R.id.btnlogin)

        btnlogin.setOnClickListener {
            val username = etUsername.text.toString()
            val password = etPassword.text.toString()

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "harap isi semua field", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val isValid = dbhelper.cekLogin(username, password)
             if (isValid){
                Toast.makeText(this, "login berhasil", Toast.LENGTH_SHORT).show()
            val intent = Intent(this,Home::class.java)

            intent.putExtra("username", username) // kirim data username
            startActivity(intent)
                //tutup MainActivity agar tidak bisa balik pakai tombol back
            finish()
          } else {
                Toast.makeText(this, "login gagal ; user tidak ditemukan" ,Toast.LENGTH_SHORT).show()

            }
        }

      }
    }
