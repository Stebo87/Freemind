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
import android.widget.*;
import java.util.*;

public class MainActivity extends Activity {
    private static final int NAVY=Color.rgb(12,31,69), BLUE=Color.rgb(24,83,166), GOLD=Color.rgb(255,184,35), BG=Color.rgb(244,247,252), INK=Color.rgb(38,48,66);
    private LinearLayout root, body;
    private int tab=0;
    private final String[] titles={
        "La memoria non è un archivio", "Perché il cielo è blu?", "Il polpo ha tre cuori", "I sogni aiutano a ricordare?",
        "Perché il ghiaccio galleggia?", "Le api comunicano danzando", "Il cervello consuma molta energia", "Gli alberi competono e collaborano",
        "La luce del Sole è antica", "Il bambù può crescere velocemente", "Perché sbadigliamo?", "Il cuore si adatta all'allenamento",
        "Gli squali sono più antichi degli alberi", "Il profumo cambia la percezione", "La Luna si allontana dalla Terra", "Le formiche coltivano funghi"
    };
    private final String[] pills={
        "Ogni volta che ricordiamo, il cervello ricostruisce una parte dell'esperienza. I ricordi non sono registrazioni perfette: possono modificarsi nel tempo.",
        "Le molecole dell'atmosfera diffondono più facilmente le lunghezze d'onda corte della luce. Per questo il cielo limpido ci appare azzurro.",
        "Due cuori spingono il sangue verso le branchie e un terzo lo invia al resto del corpo. Il sangue del polpo è bluastro grazie all'emocianina.",
        "Durante il sonno il cervello rielabora informazioni ed esperienze. Dormire bene favorisce il consolidamento di alcuni ricordi e l'apprendimento.",
        "L'acqua allo stato solido è meno densa dell'acqua liquida: la sua struttura cristallina occupa più spazio e il ghiaccio galleggia.",
        "Quando un'ape trova cibo, può eseguire una danza che comunica alle compagne direzione e distanza approssimativa della fonte.",
        "Pur rappresentando una piccola parte del peso corporeo, il cervello utilizza una quota significativa dell'energia consumata a riposo.",
        "Le relazioni tra alberi, radici, funghi e altri organismi sono complesse: in alcuni casi avvengono scambi di nutrienti e segnali chimici.",
        "La luce impiega circa 8 minuti e 20 secondi per viaggiare dal Sole alla Terra. Guardare il Sole significa osservarlo com'era poco prima.",
        "Alcune specie di bambù, in condizioni favorevoli, possono allungarsi di decine di centimetri in un solo giorno.",
        "Lo sbadiglio è un comportamento diffuso in molti vertebrati. Le sue funzioni sono ancora studiate e potrebbero essere più di una.",
        "Con l'attività aerobica regolare il cuore può diventare più efficiente nel pompare sangue, contribuendo a ridurre la frequenza a riposo.",
        "Gli squali esistevano già centinaia di milioni di anni fa, prima della comparsa dei primi alberi conosciuti.",
        "Odori e sapori sono strettamente collegati: gran parte di ciò che percepiamo come gusto dipende anche dall'olfatto.",
        "La Luna si allontana dalla Terra di circa 3,8 centimetri all'anno a causa delle interazioni mareali tra i due corpi.",
        "Alcune specie di formiche allevano funghi: portano materiale vegetale nei nidi e coltivano il fungo come fonte di nutrimento."
    };
    private final String[] details={
        "La memoria è dinamica. Il consolidamento stabilizza alcune informazioni, ma il recupero può renderle temporaneamente modificabili. Sonno, attenzione ed emozioni influenzano ciò che ricordiamo. Per studiare, il richiamo attivo — provare a recuperare un concetto senza guardare gli appunti — è spesso più efficace della semplice rilettura.",
        "Il fenomeno si chiama diffusione di Rayleigh. La diffusione è molto più intensa per le lunghezze d'onda corte. Al tramonto la luce attraversa uno strato più spesso di atmosfera: una parte maggiore delle componenti blu viene diffusa fuori dalla nostra linea di vista e prevalgono tonalità arancioni e rosse.",
        "Il sangue del polpo contiene emocianina, una proteina che usa il rame per trasportare ossigeno. Il rame le conferisce una colorazione bluastra. Il sistema circolatorio è chiuso, una caratteristica insolita tra i molluschi.",
        "Il sonno non è un'interruzione passiva. Durante diverse fasi del sonno si riattivano schemi di attività legati alle esperienze recenti. Questo processo contribuisce a selezionare e integrare le informazioni, anche se non tutti i dettagli vengono conservati.",
        "Quando l'acqua congela, i legami a idrogeno organizzano le molecole in una struttura aperta. Il volume aumenta e la densità diminuisce. È una proprietà fondamentale per gli ecosistemi acquatici: lo strato di ghiaccio in superficie isola l'acqua sottostante.",
        "La danza dell'ape mellifera è una forma di comunicazione simbolica. L'angolo rispetto alla verticale indica la direzione rispetto al Sole, mentre la durata della fase oscillante è collegata alla distanza. Le compagne integrano queste informazioni con gli odori.",
        "A riposo il cervello umano utilizza circa un quinto dell'energia del corpo, pur pesando molto meno. L'energia serve a mantenere i gradienti elettrici delle cellule nervose, comunicare e sostenere il metabolismo dei tessuti.",
        "Le reti di ife fungine possono collegare radici di piante diverse. Gli scambi dipendono da specie, ambiente e condizioni: non si tratta di una rete universale né di una collaborazione sempre vantaggiosa per tutti.",
        "La distanza media tra Terra e Sole è circa 150 milioni di chilometri. Dividendo per la velocità della luce si ottengono circa 499 secondi. La distanza varia leggermente durante l'orbita terrestre.",
        "La crescita rapida dipende dalla specie e dalle condizioni ambientali. Il bambù è una graminacea, non un albero, e alcune specie possiedono fusti che si allungano molto velocemente grazie a zone di crescita distribuite lungo il germoglio.",
        "Lo sbadiglio è contagioso in alcune specie e può essere associato a cambi di stato di vigilanza. Le spiegazioni proposte includono regolazione dell'attivazione e comunicazione sociale, ma non esiste ancora una risposta definitiva.",
        "L'allenamento aerobico può aumentare il volume di sangue pompato a ogni battito. Per questo, a parità di richiesta, il cuore può battere meno frequentemente. I cambiamenti dipendono da costanza, intensità e caratteristiche individuali.",
        "I primi squali comparvero in forme molto antiche nei mari del Paleozoico. Le prime foreste si svilupparono più tardi: la linea evolutiva degli squali è quindi più antica di quella degli alberi.",
        "L'olfatto contribuisce in modo importante alla percezione del sapore. Quando siamo raffreddati e il naso è congestionato, il cibo può sembrare meno intenso anche se lingua e papille gustative funzionano normalmente.",
        "L'attrazione gravitazionale della Luna produce maree. L'attrito associato alle maree trasferisce lentamente energia rotazionale dalla Terra all'orbita lunare: la rotazione terrestre rallenta e la Luna si allontana.",
        "Le formiche tagliafoglie non mangiano direttamente le foglie raccolte. Le usano come substrato per coltivare un fungo, che costituisce una parte essenziale della loro alimentazione. È una forma di agricoltura evoluta indipendentemente da quella umana."
    };
    private final String[][] quiz={
        {"Quale fenomeno spiega il colore blu del cielo?","Riflessione","Diffusione di Rayleigh","Rifrazione","1"},
        {"Quanti cuori ha un polpo?","Uno","Due","Tre","2"},
        {"Quanto impiega la luce del Sole per arrivare sulla Terra?","Circa 8 minuti","Un'ora","Un secondo","0"},
        {"Perché il ghiaccio galleggia?","È più denso","È meno denso","Contiene aria sempre","1"},
        {"Quale proteina trasporta ossigeno nel sangue del polpo?","Emoglobina","Emocianina","Cheratina","1"}
    };
    private final String[][] riddles={
        {"Più ne togli, più diventa grande. Che cos'è?","Una buca."},
        {"Ha città ma non case, fiumi ma non acqua e montagne senza alberi. Che cos'è?","Una mappa."},
        {"Ti appartiene, ma gli altri lo usano più di te. Che cos'è?","Il tuo nome."},
        {"Cosa sale ma non scende mai?","L'età."}
    };
    @Override public void onCreate(Bundle b){super.onCreate(b);getWindow().setStatusBarColor(NAVY);getWindow().setNavigationBarColor(NAVY);createChannel();showHome();askNotificationPermission();}
    private TextView label(String s,int size,int color,boolean bold){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);if(bold)t.setTypeface(null,Typeface.BOLD);return t;}
    private Button btn(String s,int color){Button b=new Button(this);b.setText(s);b.setTextColor(color==GOLD?NAVY:Color.WHITE);b.setTextSize(14);b.setAllCaps(false);b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(color));return b;}
    private void base(String subtitle){root=new LinearLayout(this);root.setOrientation(1);root.setBackgroundColor(BG);root.setPadding(20,18,20,12);setContentView(root);TextView brand=label("FreeMind",27,NAVY,true);root.addView(brand);TextView sub=label(subtitle,14,BLUE,true);LinearLayout.LayoutParams sl=new LinearLayout.LayoutParams(-1,-2);sl.topMargin=4;sl.bottomMargin=16;root.addView(sub,sl);ScrollView sc=new ScrollView(this);body=new LinearLayout(this);body.setOrientation(1);sc.addView(body);root.addView(sc,new LinearLayout.LayoutParams(-1,0,1));LinearLayout nav=new LinearLayout(this);nav.setGravity(Gravity.CENTER);nav.setPadding(0,10,0,0);String[] names={"Oggi","Quiz","Enigmi","Impostazioni"};for(int i=0;i<names.length;i++){final int k=i;Button b=btn(names[i],tab==i?BLUE:NAVY);LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(0,50,1);p.setMargins(3,0,3,0);nav.addView(b,p);b.setTextSize(11);b.setOnClickListener(v->{tab=k;if(k==0)showHome();else if(k==1)showQuiz();else if(k==2)showRiddle();else showSettings();});}root.addView(nav);}
    private LinearLayout card(){LinearLayout p=new LinearLayout(this);p.setOrientation(1);p.setPadding(18,18,18,18);p.setBackgroundColor(Color.WHITE);LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.bottomMargin=14;body.addView(p,lp);return p;}
    private int todayIndex(){Calendar c=Calendar.getInstance();int day=c.get(Calendar.DAY_OF_YEAR);return Math.floorMod(day*37+day/3,titles.length);}
    private void showHome(){tab=0;base("Una piccola scoperta ogni giorno");int n=todayIndex();body.addView(label("✦  PILLOLA DEL GIORNO",12,BLUE,true));LinearLayout p=card();p.addView(label(titles[n],22,NAVY,true));TextView t=label(pills[n],16,INK,false);t.setPadding(0,12,0,18);p.addView(t);Button more=btn("Approfondisci",BLUE);p.addView(more);more.setOnClickListener(v->showDetail(n));Button another=btn("Un'altra pillola",NAVY);LinearLayout.LayoutParams ap=new LinearLayout.LayoutParams(-1,52);ap.bottomMargin=14;body.addView(another,ap);another.setOnClickListener(v->showRandomPill());LinearLayout p2=card();p2.addView(label("Allena la curiosità",19,NAVY,true));p2.addView(label("Mettiti alla prova con un quiz oppure prova a risolvere un enigma.",15,INK,false));Button q=btn("Vai al quiz",GOLD);p2.addView(q);q.setOnClickListener(v->{tab=1;showQuiz();});}
    private void showRandomPill(){base("Una nuova scoperta");Random r=new Random();int n=r.nextInt(titles.length);LinearLayout p=card();p.addView(label(titles[n],22,NAVY,true));TextView t=label(pills[n],16,INK,false);t.setPadding(0,12,0,18);p.addView(t);Button more=btn("Approfondisci",BLUE);p.addView(more);more.setOnClickListener(v->showDetail(n));Button next=btn("Un'altra pillola",NAVY);p.addView(next);next.setOnClickListener(v->showRandomPill());}
    private void showDetail(int n){base("Approfondimento");LinearLayout p=card();p.addView(label(titles[n],22,NAVY,true));TextView d=label(details[n],16,INK,false);d.setPadding(0,14,0,20);p.addView(d);Button back=btn("Torna alle pillole",BLUE);p.addView(back);back.setOnClickListener(v->showHome());}
    private void showQuiz(){tab=1;base("Quiz: mettiti alla prova");int n=new Random().nextInt(quiz.length);String[] q=quiz[n];LinearLayout p=card();p.addView(label(q[0],20,NAVY,true));RadioGroup rg=new RadioGroup(this);for(int i=1;i<=3;i++){RadioButton rb=new RadioButton(this);rb.setId(ViewId.next());rb.setText(q[i]);rb.setTextSize(16);rg.addView(rb);}p.addView(rg);TextView result=label("",16,BLUE,true);result.setPadding(0,12,0,0);p.addView(result);Button check=btn("Verifica risposta",BLUE);p.addView(check);check.setOnClickListener(v->{int id=rg.getCheckedRadioButtonId();if(id==-1){result.setText("Scegli una risposta.");return;}int idx=0;for(int j=0;j<rg.getChildCount();j++)if(rg.getChildAt(j).getId()==id)idx=j;result.setText(idx==Integer.parseInt(q[4])?"Esatto! Ottimo lavoro.":"Non proprio. Riprova con un nuovo quiz!");});Button next=btn("Nuovo quiz",NAVY);p.addView(next);next.setOnClickListener(v->showQuiz());}
    private void showRiddle(){tab=2;base("Un piccolo enigma");int n=new Random().nextInt(riddles.length);LinearLayout p=card();p.addView(label("Riesci a risolverlo?",13,BLUE,true));TextView question=label(riddles[n][0],21,NAVY,true);question.setPadding(0,10,0,18);p.addView(question);TextView answer=label("",16,INK,false);Button reveal=btn("Mostra la soluzione",BLUE);p.addView(reveal);answer.setPadding(0,14,0,8);p.addView(answer);reveal.setOnClickListener(v->answer.setText(riddles[n][1]));Button next=btn("Altro enigma",NAVY);p.addView(next);next.setOnClickListener(v->showRiddle());}
    private void showSettings(){tab=3;base("Personalizza la tua esperienza");LinearLayout p=card();p.addView(label("Promemoria quotidiano",20,NAVY,true));TextView info=label("Scegli l'orario in cui ricevere una notifica con il promemoria per la tua pillola.",15,INK,false);info.setPadding(0,8,0,8);p.addView(info);TimePicker tp=new TimePicker(this);tp.setIs24HourView(true);p.addView(tp);int saved=getPreferences(0).getInt("hour",8),minute=getPreferences(0).getInt("minute",0);if(Build.VERSION.SDK_INT>=23){tp.setHour(saved);tp.setMinute(minute);}else{tp.setCurrentHour(saved);tp.setCurrentMinute(minute);}Button save=btn("Salva orario",BLUE);p.addView(save);save.setOnClickListener(v->{int h=Build.VERSION.SDK_INT>=23?tp.getHour():tp.getCurrentHour();int m=Build.VERSION.SDK_INT>=23?tp.getMinute():tp.getCurrentMinute();getPreferences(0).edit().putInt("hour",h).putInt("minute",m).putBoolean("enabled",true).apply();scheduleDaily(this,h,m);Toast.makeText(this,"Promemoria salvato",Toast.LENGTH_SHORT).show();});Button disable=btn("Disattiva promemoria",NAVY);p.addView(disable);disable.setOnClickListener(v->{cancelDaily(this);getPreferences(0).edit().putBoolean("enabled",false).apply();Toast.makeText(this,"Promemoria disattivato",Toast.LENGTH_SHORT).show();});}
    static void scheduleDaily(Context context,int hour,int minute){Calendar c=Calendar.getInstance();c.set(Calendar.HOUR_OF_DAY,hour);c.set(Calendar.MINUTE,minute);c.set(Calendar.SECOND,0);c.set(Calendar.MILLISECOND,0);if(c.getTimeInMillis()<=System.currentTimeMillis())c.add(Calendar.DAY_OF_YEAR,1);Intent i=new Intent(context,DailyNotificationReceiver.class);PendingIntent pi=PendingIntent.getBroadcast(context,100,i,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);AlarmManager am=(AlarmManager)context.getSystemService(ALARM_SERVICE);if(am!=null)am.setInexactRepeating(AlarmManager.RTC_WAKEUP,c.getTimeInMillis(),AlarmManager.INTERVAL_DAY,pi);}
    static void cancelDaily(Context context){Intent i=new Intent(context,DailyNotificationReceiver.class);PendingIntent pi=PendingIntent.getBroadcast(context,100,i,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);AlarmManager am=(AlarmManager)context.getSystemService(ALARM_SERVICE);if(am!=null)am.cancel(pi);pi.cancel();}
    private void createChannel(){if(Build.VERSION.SDK_INT>=26){NotificationChannel c=new NotificationChannel("freemind_daily","Pillola quotidiana",NotificationManager.IMPORTANCE_DEFAULT);((NotificationManager)getSystemService(NOTIFICATION_SERVICE)).createNotificationChannel(c);}}
    private void askNotificationPermission(){if(Build.VERSION.SDK_INT>=33&&checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS)!=PackageManager.PERMISSION_GRANTED)requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS},7);}
    private static class ViewId {private static int next=1000;static int next(){return next++;}}
}
