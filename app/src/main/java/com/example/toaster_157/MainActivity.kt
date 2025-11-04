package com.example.toaster_157

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.hjq.toast.Toaster

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        findViewById<Button>(R.id.button1).setOnClickListener {
            Toaster.showShort("普通Toast")
        }
        findViewById<Button>(R.id.button2).setOnClickListener {
            startActivityForResult(Intent(this, FakeWechatAuthActivity::class.java), 100)
        }
        //Step1: 点“普通Toast” 弹出的 Toast是自定义的，居中显示
        //Step2: 点“微信授权Toast” 弹出的Toast是系统的，不居中显示
        //Step3: 再点任意按钮 弹出的Toast都是系统的，不居中显示了
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        Toaster.showShort("授权后Toast")
    }
}