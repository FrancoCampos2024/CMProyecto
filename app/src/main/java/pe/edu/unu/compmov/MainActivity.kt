package pe.edu.unu.compmov

import android.app.Activity
import android.content.Intent
import android.media.MediaPlayer
import android.os.Bundle
import android.util.Log
import android.view.inputmethod.InputBinding
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import pe.edu.unu.compmov.databinding.ActivityMainBinding
import kotlin.math.log

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var mediaPlayer: MediaPlayer?=null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        //setContentView(R.layout.activity_main)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.buttonActivity2.setOnClickListener {
            startActivity(Intent(this, MainActivity2::class.java))
        }

        Log.i("LifeCycle", "onCreate: ")
    }

    override fun onStart() {
        super.onStart()
        Log.i("LifeCycle", "onStart: ")
        mediaPlayer = MediaPlayer.create(this, R.raw.quierokk)
    }

    override fun onResume() {
        super.onResume()
        Log.i("LifeCycle", "onResume: ")
        mediaPlayer?.start()
    }

    override fun onPause() {
        super.onPause()
        Log.i("LifeCycle", "onPause: ")
    }

    override fun onStop() {
        super.onStop()
        Log.i("LifeCycle", "onStop: ")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.i("LifeCycle", "onDestroy: ")
    }

    override fun onRestart() {
        super.onRestart()
        Log.i("LifeCycle", "onRestart: ")
    }

}