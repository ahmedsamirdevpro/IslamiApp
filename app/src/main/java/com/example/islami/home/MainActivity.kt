package com.example.islami.home

import android.app.Fragment
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.islami.R
import com.example.islami.databinding.ActivityMainBinding
import com.example.islami.home.tabs.hadeth.HadethFragment
import com.example.islami.home.tabs.quran.QuranFragment
import com.example.islami.home.tabs.radio.RadioFragment
import com.example.islami.home.tabs.sebha.SebhaFragment

class MainActivity : AppCompatActivity() {
    private lateinit var binding : ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        var fragment: androidx.fragment.app.Fragment
        binding.bottomNavView.setOnItemSelectedListener {
            menuItem ->
            fragment=when(menuItem.itemId){
                R.id.navigation_quran ->{
                    QuranFragment()
                }
                R.id.navigation_hadeth ->{
                    HadethFragment()
                }
                R.id.navigation_sebha ->{
                    SebhaFragment()
                }
                R.id.navigation_radio ->{
                    RadioFragment()
                }

                else -> {
                    RadioFragment()
                }
            }
            showFragment(fragment)
            return@setOnItemSelectedListener true
        }
        binding.bottomNavView.selectedItemId=R.id.navigation_quran
    }

    fun showFragment(fragment : androidx.fragment.app.Fragment) {
        supportFragmentManager.beginTransaction().replace(R.id.fragment_container,fragment).commit()
    }
}