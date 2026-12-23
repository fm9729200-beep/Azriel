package com.azriel.mod

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {
    private val red = Color.rgb(255, 35, 35)
    private val dark = Color.rgb(10, 10, 12)
    private val panel = Color.rgb(22, 22, 26)
    private var selectedGame = "com.dts.freefireth"
    private var fovColor = red
    private var espColor = Color.GREEN
    private lateinit var content: LinearLayout
    private lateinit var hideButton: Button
    private lateinit var showButton: Button

    override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); window.statusBarColor=dark; window.navigationBarColor=dark; buildScreen() }
    private fun bg(c:Int,r:Float=14f,s:Int=0)=GradientDrawable().apply { setColor(c); cornerRadius=r; if(s!=0)setStroke(2,s) }
    private fun label(t:String)=TextView(this).apply { text=t; textSize=12f; setTextColor(Color.LTGRAY); setPadding(2,8,2,6) }
    private fun section(t:String)=TextView(this).apply { text=t; textSize=13f; typeface=Typeface.DEFAULT_BOLD; setTextColor(red); setPadding(0,12,0,5) }
    private fun button(t:String, action:()->Unit)=Button(this).apply { text=t; textSize=11f; setTextColor(Color.WHITE); isAllCaps=false; background=bg(Color.rgb(105,0,0),12f,red); setOnClickListener{action()} }
    private fun toast(t:String)=Toast.makeText(this,t,Toast.LENGTH_SHORT).show()

    private fun buildScreen() {
        val root=LinearLayout(this).apply { orientation=LinearLayout.VERTICAL; setPadding(18,16,18,18); setBackgroundColor(dark) }
        val header=LinearLayout(this).apply { orientation=LinearLayout.HORIZONTAL; gravity=Gravity.CENTER_VERTICAL; setPadding(14,14,14,14); background=bg(Color.rgb(24,8,10),18f,red) }
        header.addView(TextView(this).apply { text="♛  AZRIEL MOD"; textSize=24f; setTextColor(red); typeface=Typeface.DEFAULT_BOLD },LinearLayout.LayoutParams(0,-2,1f))
        header.addView(button("X"){finish()})
        root.addView(header)
        root.addView(TextView(this).apply { text="PAINEL DE TREINAMENTO • DEMONSTRAÇÃO"; textSize=10f; setTextColor(Color.LTGRAY); gravity=Gravity.CENTER; setPadding(4,12,4,12) })
        root.addView(label("SELECIONE O JOGO"))
        val games=LinearLayout(this).apply{orientation=LinearLayout.HORIZONTAL}
        games.addView(button("FF NORMAL"){selectedGame="com.dts.freefireth";toast("FF Normal selecionado")},LinearLayout.LayoutParams(0,48,1f).apply{rightMargin=6})
        games.addView(button("FF MAX"){selectedGame="com.dts.freefiremax";toast("FF MAX selecionado")},LinearLayout.LayoutParams(0,48,1f).apply{leftMargin=6})
        root.addView(games)
        root.addView(button("ABRIR JOGO SELECIONADO"){launchGame()},LinearLayout.LayoutParams(-1,50).apply{topMargin=10;bottomMargin=12})
        content=LinearLayout(this).apply{orientation=LinearLayout.VERTICAL;setPadding(14,12,14,14);background=bg(panel,18f,Color.rgb(100,0,0))}
        root.addView(content,LinearLayout.LayoutParams(-1,0,1f))
        content.addView(section("VISUALIZAÇÃO — DEMONSTRAÇÃO"))
        addToggle("ESP LINE — alvo fictício"); addToggle("ESP BOX — alvo fictício"); addToggle("ESP NAME — alvo fictício"); addToggle("ESP LIFE — barra fictícia")
        content.addView(section("MIRA / FOV — SIMULADOR")); addToggle("AIM ASSIST — simulação local")
        content.addView(label("PONTO DE TREINO"))
        val target=Spinner(this); target.adapter=ArrayAdapter(this,android.R.layout.simple_spinner_dropdown_item,listOf("Head","Neck","Chest")); content.addView(target)
        val fovText=label("FOV: 120"); content.addView(fovText)
        val seek=SeekBar(this).apply { max=300; progress=120; progressTintList=android.content.res.ColorStateList.valueOf(red); thumbTintList=android.content.res.ColorStateList.valueOf(red); setOnSeekBarChangeListener(object:SeekBar.OnSeekBarChangeListener{override fun onProgressChanged(s:SeekBar?,p:Int,u:Boolean){fovText.text="FOV: $p"};override fun onStartTrackingTouch(s:SeekBar?){};override fun onStopTrackingTouch(s:SeekBar?){}}) }; content.addView(seek)
        val colors=LinearLayout(this).apply{orientation=LinearLayout.HORIZONTAL}
        colors.addView(button("COR FOV"){fovColor=if(fovColor==red)Color.GREEN else if(fovColor==Color.GREEN)Color.CYAN else red;toast("Cor do FOV alterada")},LinearLayout.LayoutParams(0,44,1f).apply{rightMargin=5})
        colors.addView(button("COR ESP"){espColor=if(espColor==Color.GREEN)Color.CYAN else if(espColor==Color.CYAN)Color.YELLOW else Color.GREEN;toast("Cor ESP alterada")},LinearLayout.LayoutParams(0,44,1f).apply{leftMargin=5}); content.addView(colors)
        content.addView(TextView(this).apply{text="Aviso: ESP e mira são demonstrações locais. O app não lê a tela ou memória do Free Fire, não acompanha jogadores reais, não injeta código e não oferece anti-ban.";textSize=11f;setTextColor(Color.LTGRAY);setPadding(4,12,4,4)})
        val bottom=LinearLayout(this).apply{orientation=LinearLayout.HORIZONTAL;gravity=Gravity.CENTER}
        hideButton=button("ESCONDER PAINEL"){content.visibility=View.GONE;hideButton.visibility=View.GONE;showButton.visibility=View.VISIBLE}
        showButton=button("MOSTRAR PAINEL"){content.visibility=View.VISIBLE;hideButton.visibility=View.VISIBLE;showButton.visibility=View.GONE};showButton.visibility=View.GONE
        bottom.addView(hideButton,LinearLayout.LayoutParams(0,48,1f).apply{rightMargin=5});bottom.addView(showButton,LinearLayout.LayoutParams(0,48,1f).apply{leftMargin=5});root.addView(bottom,LinearLayout.LayoutParams(-1,52).apply{topMargin=10})
        setContentView(root)
    }
    private fun addToggle(name:String){
        val row=LinearLayout(this).apply{orientation=LinearLayout.HORIZONTAL;gravity=Gravity.CENTER_VERTICAL;setPadding(8,2,8,2);background=bg(Color.rgb(31,31,35),10f)}
        row.addView(TextView(this).apply{text=name;textSize=12f;setTextColor(Color.WHITE)},LinearLayout.LayoutParams(0,42,1f))
        val sw=Switch(this).apply{textOff="OFF";textOn="ON";setTextColor(Color.WHITE);thumbTintList=android.content.res.ColorStateList.valueOf(Color.WHITE);setOnCheckedChangeListener{_,checked->text=if(checked)"ON" else "OFF";trackTintList=android.content.res.ColorStateList.valueOf(if(checked)Color.GREEN else Color.GRAY);toast("$name: ${if(checked)"ON" else "OFF"} (demo)")}}
        row.addView(sw);content.addView(row,LinearLayout.LayoutParams(-1,46).apply{bottomMargin=5})
    }
    private fun launchGame(){val i=packageManager.getLaunchIntentForPackage(selectedGame);if(i!=null)startActivity(i) else toast("Jogo selecionado não encontrado neste aparelho")}
}
