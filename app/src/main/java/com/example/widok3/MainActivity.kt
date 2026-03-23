package com.example.widok3

import android.os.Bundle
import android.widget.RadioButton
import android.widget.SeekBar
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.widok3.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.glosnoscSeekBar.setOnSeekBarChangeListener(object: SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(p0: SeekBar?, p1: Int, p2: Boolean) {
                binding.glosnosc.text = "Głośność: $p1"
            }
            override fun onStartTrackingTouch(p0: SeekBar?) {}
            override fun onStopTrackingTouch(p0: SeekBar?) {}
        })
        binding.jasnoscSeekBar.setOnSeekBarChangeListener(object: SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(p0: SeekBar?, p1: Int, p2: Boolean) {
                binding.jasnosc.text = "Jasność: $p1"
            }
            override fun onStartTrackingTouch(p0: SeekBar?) {}
            override fun onStopTrackingTouch(p0: SeekBar?) {}
        })
        binding.subskrybujNwsCheck.setOnClickListener {
            Toast.makeText(this,"zasubskrybowane", Toast.LENGTH_SHORT).show()
        }
        binding.subskrybujSmsCheck.setOnClickListener {
            Toast.makeText(this,"zasubskrybowane", Toast.LENGTH_SHORT).show()
        }
        binding.radioGroup.setOnCheckedChangeListener { group, i ->
            if(i != -1){
                val checked = group.findViewById<RadioButton>(i)
                Toast.makeText(this,"wybrałeś: ${checked.text}", Toast.LENGTH_SHORT).show()
            }
        }
        binding.resetuj.setOnClickListener {
            binding.jasnoscSeekBar.progress = 50
            binding.glosnoscSeekBar.progress = 50
            binding.radioGroup.clearCheck()
            binding.subskrybujNwsCheck.isChecked = false
            binding.subskrybujSmsCheck.isChecked = false
        }
    }
}
