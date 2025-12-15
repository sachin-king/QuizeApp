package com.example.quizeapp
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity


class ResultActivity : AppCompatActivity() {




    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.result)
        //setContentView(R.layout.activity_main)
        val tvName: TextView =findViewById(R.id.tv_Name)
        val tvScore: TextView =findViewById(R.id.tv_score)
        val btnFinish: Button =findViewById(R.id.btn_finish)

        tvName.text = intent.getStringExtra(Constant.USER_NAME)

        val totalQuestion = intent.getIntExtra(Constant.TOTAL_QUESTION,0)
        val correctAnswer = intent.getIntExtra(Constant.CORRECT_ANSWER,0)

        //tvScore.text = "Your score is $correctAnswer out of $totalQuestion"
        tvScore.text = getString(R.string.score_text, correctAnswer, totalQuestion)


        btnFinish.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
        }





    }
}