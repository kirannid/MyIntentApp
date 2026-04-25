package com.modul5.myintentapp

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.RadioGroup
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MoveForResultActivity : AppCompatActivity(), View.OnClickListener {
    private lateinit var btnChoose: Button
    private lateinit var rgClub: RadioGroup

    companion object {
        const val EXTRA_SELECTED_VALUE = "extra_selected_value"
        const val RESULT_CODE = 110
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_move_for_result)

        btnChoose = findViewById(R.id.btn_choose)
        rgClub = findViewById(R.id.rg_club)

        btnChoose.setOnClickListener(this)
    }

    override fun onClick(v: View?) {
        if (v?.id == R.id.btn_choose) {
            if (rgClub.checkedRadioButtonId > 0) {
                var value = ""
                var logo = 0
                when (rgClub.checkedRadioButtonId) {
                    R.id.rb_Barcelona -> {
                        value = "Barcelona"
                        logo = R.drawable.logo_barcelona
                    }
                    R.id.rb_Arsenal -> {
                        value = "Arsenal"
                        logo = R.drawable.logo_arsenal
                    }
                    R.id.rb_Ac_Milan -> {
                        value = "AC Milan"
                        logo = R.drawable.logo_ac_milan
                    }
                    R.id.rb_Napoli -> {
                        value = "Napoli"
                        logo = R.drawable.logo_napoli
                    }
                }
                val resultIntent = Intent()
                resultIntent.putExtra(EXTRA_SELECTED_VALUE, value)
                resultIntent.putExtra("EXTRA_LOGO", logo)
                setResult(RESULT_CODE, resultIntent)
                finish()
            }
        }
    }
}