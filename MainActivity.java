package it.freemind.app;

import android.Manifest;
import android.app.*;
import android.content.*;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import java.util.*;

public class MainActivity extends Activity {
    private final int navy=Color.rgb(19,35,72), blue=Color.rgb(35,76,145), gold=Color.rgb(255,184,55), pale=Color.rgb(244,247,252);
    private LinearLayout root, body;
    private int current=0;
    private final String[] titles={"La memoria non è un archivio","Perché il cielo è blu?","Il polpo ha tre cuori","La regola dei due minuti","I funghi comunicano sottoterra","La luce del Sole non è istantanea"};
    private final String[] texts={
        "Il cervello non conserva i ricordi come file identici: ogni volta che ricordiamo, ricostruiamo una parte dell'esperienza. Per questo un ricordo può cambiare nel tempo.",
        "La luce solare contiene tutti i colori. Nell'atmosfera, le molecole diffondono soprattutto le lunghezze d'onda corte, come il blu: è il fenomeno chiamato diffusione di Rayleigh.",
        "Due cuori pompano sangue verso le branchie e il terzo lo invia al resto del corpo. Quando il polpo nuota, il cuore principale rallenta: per questo spesso preferisce strisciare.",
        "Se un'attività richiede meno di due minuti, falla subito: è una piccola strategia per ridurre l'accumulo di incombenze. Non è una legge universale, ma un utile punto di partenza.",
        "Le ife dei funghi formano reti sotterranee che collegano organismi e radici. Attraverso queste reti possono avvenire scambi di nutrienti e segnali chimici, in sistemi complessi ancora studiati.",
        "La luce viaggia a circa 300.000 chilometri al secondo e impiega poco più di otto minuti per arrivare dal Sole alla Terra. Quando guardi il Sole, lo vedi com'era otto minuti fa."
    };
    private final String[] details={
        "La memoria è dinamica. Il consolidamento stabilizza alcune informazioni, ma il recupero può renderle temporaneamente modificabili. Sonno, attenzione ed emozioni influenzano ciò che ricordiamo. Un buon metodo di studio è il richiamo attivo: provare a recuperare un concetto senza guardare gli appunti.",
        "La diffusione di Rayleigh è molto più intensa per le lunghezze d'onda corte: in condizioni ideali è inversamente proporzionale alla quarta potenza della lunghezza d'onda. Al tramonto la luce attraversa più atmosfera e una parte maggiore del blu viene diffusa fuori dalla linea di vista: prevalgono arancio e rosso.",
        "Il sangue del polpo contiene emocianina, una proteina con rame che trasporta ossigeno e gli conferisce una tonalità bluastra. Il suo sistema circolatorio è chiuso, una caratteristica insolita tra i molluschi.",
        "La regola dei due minuti è associata ai metodi di produttività personale. È utile per micro-attività, ma non deve interrompere un lavoro importante: raggruppare le piccole cose può essere più efficiente.",
        "Queste reti sono spesso chiamate, in modo divulgativo, 'wood wide web'. La metafora non significa che gli alberi si scambino messaggi come esseri umani: gli scambi dipendono da specie, condizioni ambientali e relazioni ecologiche.",
        "La distanza media Terra-Sole è circa 150 milioni di chilometri. Dividendo questa distanza per la velocità della luce si ottengono circa 499 secondi, cioè 8 minuti e 19 secondi."
    };
    @Override public void onCreate(Bundle b){super.onCreate(b); getWindow().setStatusBarColor(navy); getWindow().setNavigationBarColor(navy); createChannel(); showHome(); scheduleDaily(); askNotificationPermission();}
    private TextView text(String s,int size,int color,boolean bold){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);if(bold)t.setTypeface(null,Typeface.BOLD);return t;}
    private void base(String heading){root=new LinearLayout(this);root.setOrientation(1);root.setBackgroundColor(pale);root.setPadding(22,18,22,18);setContentView(root); TextView brand=text("FreeMind  ✦",26,navy,true);root.addView(brand);TextView sub=text(heading,14,blue,true);LinearLayout.LayoutParams sp=new LinearLayout.LayoutParams(-1,-2);sp.topMargin=12;sp.bottomMargin=14;root.addView(sub,sp); ScrollView scroll=new ScrollView(this);body=new LinearLayout(this);body.setOrientation(1);scroll.addView(body);root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1)); LinearLayout nav=new LinearLayout(this);nav.setGravity(Gravity.CENTER);nav.setPadding(0,12,0,0);String[] labels={"Oggi","Quiz","Impostazioni"};for(int i=0;i<3;i++){final int k=i;Button b=button(labels[i],i==current?blue:navy);LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(0,52,1);p.setMargins(4,0,4,0);nav.addView(b,p);b.setOnClickListener(v->{current=k;if(k==0)showHome();else if(k==1)showQuiz();else showSettings();});}root.addView(nav);}
    private Button button(String s,int c){Button b=new Button(this);b.setText(s);b.setTextColor(Color.WHITE);b.setTextSize(13);b.setAllCaps(false);b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(c));return b;}
    private LinearLayout panel(){LinearLayout p=new LinearLayout(this);p.setOrientation(1);p.setPadding(18,18,18,18);p.setBackgroundColor(Color.WHITE);LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.bottomMargin=14;body.addView(p,lp);return p;}
    private void showHome(){current=0;base("Una piccola scoperta ogni giorno");int n=new Random().nextInt(titles.length);TextView tag=text("PILLOLA DEL GIORNO",12,blue,true);body.addView(tag);LinearLayout p=panel();p.addView(text(titles[n],22,navy,true));TextView t=text(texts[n],16,Color.DKGRAY,false);t.setPadding(0,12,0,18);p.addView(t);Button more=button("Approfondisci",blue);p.addView(more);more.setOnClickListener(v->showDetail(n));Button another=button("Un'altra pillola",navy);LinearLayout.LayoutParams ap=new LinearLayout.LayoutParams(-1,52);ap.bottomMargin=18;body.addView(another,ap);another.setOnClickListener(v->showHome());LinearLayout p2=panel();p2.addView(text("Allena la curiosità",19,navy,true));p2.addView(text("Ogni giorno puoi scoprire qualcosa di nuovo, mettere alla prova la memoria e approfondire gli argomenti che ti incuriosiscono.",15,Color.DKGRAY,false));Button quiz=button("Vai al quiz",gold);quiz.setTextColor(navy);p2.addView(quiz);quiz.setOnClickListener(v->{current=1;showQuiz();});}
    private void showDetail(int n){base("Approfondimento");LinearLayout p=panel();p.addView(text(titles[n],22,navy,true));TextView t=text(details[n],16,Color.DKGRAY,false);t.setPadding(0,14,0,20);p.addView(t);Button back=button("Torna alle pillole",blue);p.addView(back);back.setOnClickListener(v->showHome());}
    private void showQuiz(){current=1;base("Quiz del giorno");String[][] q={{"Quale fenomeno spiega il colore blu del cielo?","Riflessione","Diffusione di Rayleigh","Rifrazione","1"},{"Quanti cuori ha un polpo?","Uno","Due","Tre","2"},{"Quanto impiega la luce del Sole per arrivare sulla Terra?","Circa 8 minuti","Un'ora","Un secondo","0"}};int n=new Random().nextInt(q.length);LinearLayout p=panel();p.addView(text(q[n][0],20,navy,true));RadioGroup rg=new RadioGroup(this);for(int i=1;i<=3;i++){RadioButton rb=new RadioButton(this);rb.setText(q[n][i]);rb.setTextSize(16);rg.addView(rb);}p.addView(rg);TextView result=text("",16,blue,true);result.setPadding(0,14,0,0);p.addView(result);Button check=button("Verifica risposta",blue);p.addView(check);check.setOnClickListener(v->{int id=rg.getCheckedRadioButtonId();if(id==-1){result.setText("Scegli una risposta.");return;}int idx=rg.indexOfChild(findViewById(id));result.setText(idx==Integer.parseInt(q[n][4])?"Esatto! Ottimo lavoro.":"Non proprio. Riprova con la prossima pillola!");});Button next=button("Nuovo quiz",navy);p.addView(next);next.setOnClickListener(v->showQuiz());}
    private void showSettings(){current=2;base("Personalizza la tua esperienza");LinearLayout p=panel();p.addView(text("Promemoria quotidiano",20,navy,true));p.addView(text("Scegli l'orario in cui ricevere una pillola di conoscenza.",15,Color.DKGRAY,false));TimePicker tp=new TimePicker(this);tp.setIs24HourView(true);p.addView(tp);Button save=button("Salva orario",blue);p.addView(save);save.setOnClickListener(v->{Calendar c=Calendar.getInstance();if(Build.VERSION.SDK_INT>=23){c.set(Calendar.HOUR_OF_DAY,tp.getHour());c.set(Calendar.MINUTE,tp.getMinute());}else{c.set(Calendar.HOUR_OF_DAY,tp.getCurrentHour());c.set(Calendar.MINUTE,tp.getCurrentMinute());}c.set(Calendar.SECOND,0);if(c.before(Calendar.getInstance()))c.add(Calendar.DAY_OF_YEAR,1);Intent i=new Intent(this,DailyNotificationReceiver.class);PendingIntent pi=PendingIntent.getBroadcast(this,100,i,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);AlarmManager am=(AlarmManager)getSystemService(ALARM_SERVICE);am.setInexactRepeating(AlarmManager.RTC_WAKEUP,c.getTimeInMillis(),AlarmManager.INTERVAL_DAY,pi);Toast.makeText(this,"Promemoria salvato",Toast.LENGTH_SHORT).show();});}
    private void createChannel(){if(Build.VERSION.SDK_INT>=26){NotificationChannel c=new NotificationChannel("freemind_daily","Pillola quotidiana",NotificationManager.IMPORTANCE_DEFAULT);((NotificationManager)getSystemService(NOTIFICATION_SERVICE)).createNotificationChannel(c);}}
    private void scheduleDaily(){/* L'orario viene impostato dalla schermata Impostazioni. */}
    private void askNotificationPermission(){if(Build.VERSION.SDK_INT>=33&&checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS)!=PackageManager.PERMISSION_GRANTED)requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS},7);}
}
