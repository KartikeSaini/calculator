package com.example.calculator

import android.os.Bundle
import android.text.method.ScrollingMovementMethod
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import javax.script.ScriptEngine
import javax.script.ScriptEngineManager
import kotlin.math.exp

class MainActivity : AppCompatActivity() {
    private lateinit var expression: TextView
    private lateinit var result: TextView
    private lateinit var clear : AppCompatButton
    private lateinit var backSpace : AppCompatButton
    private lateinit var percent : AppCompatButton
    private lateinit var divide : AppCompatButton
    private lateinit var multiply : AppCompatButton
    private lateinit var add : AppCompatButton
    private lateinit var subtract : AppCompatButton
    private lateinit var equal : AppCompatButton
    private lateinit var dot : AppCompatButton
    private lateinit var zero: AppCompatButton
    private lateinit var doubleZero: AppCompatButton
    private lateinit var one : AppCompatButton
    private lateinit var two: AppCompatButton
    private lateinit var three: AppCompatButton
    private lateinit var four: AppCompatButton
    private lateinit var five: AppCompatButton
    private lateinit var six: AppCompatButton
    private lateinit var seven: AppCompatButton
    private lateinit var eight: AppCompatButton
    private lateinit var nine: AppCompatButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        findAllByIds()
        expression.movementMethod = ScrollingMovementMethod()
        expression.isActivated = true
        expression.isPressed = true

        var str: String

        clear.setOnClickListener {
            expressionText("0")
            expression.textSize = 60F
            result.textSize = 30F
            resultText()
        }

        backSpace.setOnClickListener {
            if (expression.text.toString().isNotEmpty()){
                val lastIndex = expression.text.toString().lastIndex
                str = expression.text.toString().substring(0,lastIndex)
                expressionText(str)
                resultText()
            }
        }

        percent.setOnClickListener {
            if (expression.text.toString().endsWith("%")||expression.text.toString().endsWith("/")
                ||expression.text.toString().endsWith("*")||expression.text.toString().endsWith("+")||
                expression.text.toString().endsWith("-")||expression.text.toString().endsWith(".")){
                str = expression.text.toString()
            }
            else{
                str = expression.text.toString() + "%"
                expressionText(str)
            }
        }

        divide.setOnClickListener {
            if (expression.text.toString().endsWith("%")||expression.text.toString().endsWith("/")
                ||expression.text.toString().endsWith("*")||expression.text.toString().endsWith("+")||
                expression.text.toString().endsWith("-")||expression.text.toString().endsWith(".")){
                str = expression.text.toString()
            }
            else{
                str = expression.text.toString() + "/"
                expressionText(str)
            }
        }

        multiply.setOnClickListener {
            if (expression.text.toString().endsWith("%")||expression.text.toString().endsWith("/")
                ||expression.text.toString().endsWith("*")||expression.text.toString().endsWith("+")||
                expression.text.toString().endsWith("-")||expression.text.toString().endsWith(".")){
                str = expression.text.toString()
            }
            else{
                str = expression.text.toString() + "*"
                expressionText(str)
            }
        }

        add.setOnClickListener {
            if (expression.text.toString().endsWith("%")||expression.text.toString().endsWith("/")
                ||expression.text.toString().endsWith("*")||expression.text.toString().endsWith("+")||
                expression.text.toString().endsWith("-")||expression.text.toString().endsWith(".")){
                str = expression.text.toString()
            }
            else{
                str = expression.text.toString() + "+"
                expressionText(str)
            }
        }
        subtract.setOnClickListener {
            if (expression.text.toString().endsWith("%")||expression.text.toString().endsWith("/")
                ||expression.text.toString().endsWith("*")||expression.text.toString().endsWith("+")||
                expression.text.toString().endsWith("-")||expression.text.toString().endsWith(".")){
                str = expression.text.toString()
            }
            else{
                str = expression.text.toString() + "-"
                expressionText(str)
            }
        }

        equal.setOnClickListener {
            expression.textSize = 30F
            result.textSize = 60F
        }

        dot.setOnClickListener {
            if (expression.text.toString().endsWith("%")||expression.text.toString().endsWith("/")
                ||expression.text.toString().endsWith("*")||expression.text.toString().endsWith("+")||
                expression.text.toString().endsWith("-")||expression.text.toString().endsWith(".")){
                str = expression.text.toString()
            }
            else{
                str = expression.text.toString() + "."
                expressionText(str)
            }
        }

        zero.setOnClickListener {
            if (expression.text.toString().startsWith("0")){
                str = expression.text.toString().replace("0","") + "0"
                expressionText(str)
            }
            else{
                str = expression.text.toString() + "0"
                expressionText(str)
                resultText()
            }
        }

        doubleZero.setOnClickListener {
            if (expression.text.toString().startsWith("0")){
                str = expression.text.toString().replace("0","") + "00"
                expressionText(str)
            }
            else{
                str = expression.text.toString() + "00"
                expressionText(str)
                resultText()
            }
        }

        one.setOnClickListener {
            if (expression.text.toString().startsWith("0")){
                str = expression.text.toString().replace("0","") + "1"
                expressionText(str)
            }
            else{
                str = expression.text.toString() + "1"
                expressionText(str)
                resultText()
            }
        }

        two.setOnClickListener {
            if (expression.text.toString().startsWith("0")){
                str = expression.text.toString().replace("0","") + "2"
                expressionText(str)
            }
            else{
                str = expression.text.toString() + "2"
                expressionText(str)
                resultText()
            }
        }

        three.setOnClickListener {
            if (expression.text.toString().startsWith("0")){
                str = expression.text.toString().replace("0","") + "3"
                expressionText(str)
            }
            else{
                str = expression.text.toString() + "3"
                expressionText(str)
                resultText()
            }
        }

        four.setOnClickListener {
            if (expression.text.toString().startsWith("0")){
                str = expression.text.toString().replace("0","") + "4"
                expressionText(str)
            }
            else{
                str = expression.text.toString() + "4"
                expressionText(str)
                resultText()
            }
        }

        five.setOnClickListener {
            if (expression.text.toString().startsWith("0")){
                str = expression.text.toString().replace("0","") + "5"
                expressionText(str)
            }
            else{
                str = expression.text.toString() + "5"
                expressionText(str)
                resultText()
            }
        }

        six.setOnClickListener {
            if (expression.text.toString().startsWith("0")){
                str = expression.text.toString().replace("0","") + "6"
                expressionText(str)
            }
            else{
                str = expression.text.toString() + "6"
                expressionText(str)
                resultText()
            }
        }

        seven.setOnClickListener {
            if (expression.text.toString().startsWith("0")){
                str = expression.text.toString().replace("0","") + "7"
                expressionText(str)
            }
            else{
                str = expression.text.toString() + "7"
                expressionText(str)
                resultText()
            }
        }

        eight.setOnClickListener {
            if (expression.text.toString().startsWith("0")){
                str = expression.text.toString().replace("0","") + "8"
                expressionText(str)
            }
            else{
                str = expression.text.toString() + "8"
                expressionText(str)
                resultText()
            }
        }

        nine.setOnClickListener {
            if (expression.text.toString().startsWith("0")){
                str = expression.text.toString().replace("0","") + "9"
                expressionText(str)
            }
            else{
                str = expression.text.toString() + "9"
                expressionText(str)
                resultText()
            }
        }


    }

    private fun findAllByIds(){

        expression = findViewById(R.id.expression)
        result = findViewById(R.id.result)
        clear = findViewById(R.id.clear)
        backSpace = findViewById(R.id.backSpace)
        percent = findViewById(R.id.percentage)
        divide = findViewById(R.id.divide)
        multiply = findViewById(R.id.multiply)
        add = findViewById(R.id.add)
        subtract = findViewById(R.id.subtract)
        equal = findViewById(R.id.equals)
        dot = findViewById(R.id.dot)
        zero = findViewById(R.id.zero)
        doubleZero = findViewById(R.id.Doublezero)
        one = findViewById(R.id.one)
        two = findViewById(R.id.two)
        three = findViewById(R.id.three)
        four = findViewById(R.id.four)
        five = findViewById(R.id.five)
        six = findViewById(R.id.six)
        seven = findViewById(R.id.seven)
        eight = findViewById(R.id.eight)
        nine = findViewById(R.id.nine)


    }
    private fun expressionText(str: String){
        expression.text = str
    }

    private fun resultText(){
        val exp = expression.text.toString()
        val engine: ScriptEngine = ScriptEngineManager().getEngineByName("rhino")
        try{
            val res = engine.eval(exp)
            if (res.toString().endsWith(".0")){
                result.text = "=" + res.toString().replace(".0","")
            }
            else{
                result.text = "=$res"
            }
        }
        catch (e: Exception){
            expression.text = expression.text.toString()
            result.text = expression.text.toString()
        }
    }
}