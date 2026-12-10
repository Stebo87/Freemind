package it.freemind.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MainActivity extends Activity {
    private static final int BG = Color.rgb(8,15,32);
    private static final int CARD = Color.rgb(18,31,57);
    private static final int GOLD = Color.rgb(217,182,111);
    private static final int WHITE = Color.rgb(245,246,250);
    private static final int MUTED = Color.rgb(169,181,201);
    private LinearLayout page;
    private String category = "TUTTE";
    private Pill current;
    private final Random random = new Random();
    private final List<Pill> pills = new ArrayList<>();

    private static class Pill {
        String category, title, intro, detail;
        Pill(String c, String t, String i, String d) {
            category=c; title=t; intro=i; detail=d;
        }
    }

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(BG);
        getWindow().setNavigationBarColor(BG);
        loadContent();
        render();
        choosePill();
    }

    private void add(String c, String t, String i, String d) {
        pills.add(new Pill(c,t,i,d));
    }

    private void loadContent() {
        add("SCIENZA","Il cervello continua a cambiare","Il cervello può modificare le proprie connessioni per tutta la vita.","Questa capacità si chiama neuroplasticità. Quando impari o ripeti un'attività, alcune connessioni tra neuroni possono rafforzarsi. Possiamo quindi acquisire nuove abilità anche in età adulta.");
        add("SCIENZA","Perché il cielo è blu?","L'atmosfera diffonde la luce blu più efficacemente di quella rossa.","La luce solare contiene molti colori. Le molecole dell'atmosfera diffondono maggiormente le lunghezze d'onda corte: per questo il cielo ci appare blu. Il fenomeno è chiamato diffusione di Rayleigh.");
        add("SCIENZA","Il corpo comunica con impulsi elettrici","I neuroni trasmettono informazioni usando segnali elettrici e chimici.","Le cellule nervose mantengono una differenza di carica tra interno ed esterno. Quando si attivano, generano impulsi che viaggiano lungo i neuroni e coordinano sensazioni e movimenti.");
        add("SCIENZA","L'acqua calda può congelare prima?","In alcune condizioni l'acqua inizialmente più calda può congelare prima.","È noto come effetto Mpemba. Non si verifica sempre: può dipendere da evaporazione, convezione, contenitore e condizioni iniziali. È un fenomeno ancora studiato.");
        add("SCIENZA","Il DNA è incredibilmente compatto","Il DNA contenuto in una cellula, se disteso, misura circa due metri.","Il DNA è ripiegato e organizzato in cromosomi. Questo sistema permette di conservare una quantità enorme di informazioni biologiche in uno spazio microscopico.");
        add("UNIVERSO","Un giorno su Venere dura più di un anno","Venere ruota su se stesso più lentamente di quanto orbiti intorno al Sole.","Una rotazione completa rispetto alle stelle dura circa 243 giorni terrestri, mentre un'orbita intorno al Sole dura circa 225 giorni.");
        add("UNIVERSO","La luce del Sole è già vecchia di otto minuti","La luce impiega circa otto minuti e venti secondi per arrivare sulla Terra.","Quando osserviamo il Sole, lo vediamo com'era poco più di otto minuti fa. La luce viaggia velocemente, ma le distanze astronomiche sono enormi.");
        add("UNIVERSO","Saturno ha una densità inferiore all'acqua","La densità media di Saturno è inferiore a quella dell'acqua.","Si dice spesso che Saturno potrebbe galleggiare in un oceano abbastanza grande. È un paragone teorico: non esiste un contenitore adatto per provarlo davvero.");
        add("UNIVERSO","Lo spazio non è completamente vuoto","Anche nelle regioni più vuote esistono particelle, radiazione e campi.","Il vuoto cosmico contiene quantità molto basse di materia, ma non è un nulla assoluto. È attraversato da radiazione elettromagnetica e permeato da campi fisici.");
        add("UNIVERSO","I tramonti su Marte possono essere blu","La polvere marziana può rendere bluastre le zone vicine al Sole al tramonto.","La polvere fine nell'atmosfera di Marte diffonde la luce in modo diverso rispetto all'atmosfera terrestre. I rover hanno fotografato tramonti con tonalità insolite.");
        add("STORIA","Cleopatra visse più vicino a noi che alle piramidi","Cleopatra visse circa 2.500 anni dopo la costruzione della Grande Piramide.","La Grande Piramide fu costruita nel III millennio a.C. Cleopatra visse nel I secolo a.C.: il tempo che la separava dalla piramide era maggiore di quello che ci separa da lei.");
        add("STORIA","I Vichinghi non avevano elmi con le corna","Le tipiche corna degli elmi vichinghi sono soprattutto un'invenzione moderna.","Non esistono prove archeologiche che gli elmi da guerra vichinghi avessero corna. L'immagine si diffuse molto più tardi, anche grazie a costumi teatrali e rappresentazioni ottocentesche.");
        add("STORIA","Oxford è più antica dell'impero azteco","L'insegnamento a Oxford è documentato già nell'XI secolo.","A Oxford si insegnava già nel 1096. L'impero azteco si sviluppò molti secoli dopo, nel Messico centrale.");
        add("STORIA","La prima fotografia richiese molte ore","Le prime tecniche fotografiche richiedevano esposizioni lunghissime.","La fotografia realizzata da Nicéphore Niépce intorno al 1826-1827 richiese un'esposizione di molte ore. Le tecniche successive ridussero progressivamente i tempi.");
        add("STORIA","I samurai non erano solo combattenti","I samurai ebbero ruoli militari, amministrativi e politici in Giappone.","Nel corso dei secoli la classe dei samurai cambiò molto. In alcuni periodi molti ricoprirono incarichi burocratici e culturali, oltre a quelli militari.");
        add("TECNOLOGIA","Il primo sito web è ancora consultabile","Il primo sito web fu creato al CERN e spiegava il progetto World Wide Web.","Tim Berners-Lee sviluppò il World Wide Web al CERN. Il primo sito descriveva come funzionava il sistema di pagine collegate e come crearne di nuove.");
        add("TECNOLOGIA","Il GPS funziona anche grazie alla relatività","Gli orologi dei satelliti GPS devono correggere effetti previsti dalla relatività.","La velocità dei satelliti e la gravità a cui sono sottoposti fanno scorrere i loro orologi a ritmi leggermente diversi da quelli sulla Terra. Senza correzioni, la posizione accumulerebbe errori.");
        add("TECNOLOGIA","Il codice QR nasce nelle fabbriche","Il codice QR fu inventato in Giappone per tracciare componenti automobilistici.","Fu sviluppato nel 1994 da Denso Wave per identificare rapidamente parti e componenti. La sua capacità di contenere informazioni ne ha favorito la diffusione.");
        add("TECNOLOGIA","Il primo mouse era di legno","Uno dei primi prototipi di mouse per computer aveva un involucro in legno.","Douglas Engelbart e il suo gruppo svilupparono il dispositivo negli anni Sessanta. Il prototipo utilizzava rotelle per rilevare il movimento.");
        add("TECNOLOGIA","Internet e Web non sono la stessa cosa","Internet è la rete; il Web è uno dei servizi che funzionano su di essa.","Internet è l'infrastruttura che collega dispositivi e reti. Il World Wide Web è un sistema di documenti e risorse collegati, accessibili tramite protocolli come HTTP.");
    }

    private void render() {
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(dp(22),dp(22),dp(22),dp(28));
        page.setBackgroundColor(BG);
        scroll.addView(page);
        setContentView(scroll);

        page.addView(label("FreeMind",30,GOLD,true));
        TextView subtitle = label("Una piccola scoperta alla volta.",14,MUTED,false);
        LinearLayout.LayoutParams s = lp(); s.topMargin=dp(3); page.addView(subtitle,s);

        TextView heading = label("Cosa vuoi scoprire oggi?",21,WHITE,true);
        LinearLayout.LayoutParams h=lp(); h.topMargin=dp(25); h.bottomMargin=dp(12); page.addView(heading,h);

        String[] categories={"TUTTE","SCIENZA","UNIVERSO","STORIA","TECNOLOGIA"};
        LinearLayout chips = new LinearLayout(this);
        chips.setOrientation(LinearLayout.VERTICAL);
        page.addView(chips,lp());
        for(String c:categories) {
            Button b=new Button(this);
            b.setText(c); b.setAllCaps(false); b.setTextSize(13);
            b.setTypeface(Typeface.DEFAULT,Typeface.BOLD);
            b.setTextColor(category.equals(c)?BG:WHITE);
            b.setBackground(bg(category.equals(c)?GOLD:CARD,12));
            LinearLayout.LayoutParams p=lp(); p.bottomMargin=dp(6);
            chips.addView(b,p);
            b.setOnClickListener(v->{category=c; render(); choosePill();});
        }

        TextView tag=label("LA TUA PILLOLA",12,GOLD,true);
        LinearLayout.LayoutParams tp=lp(); tp.topMargin=dp(20); tp.bottomMargin=dp(10); page.addView(tag,tp);

        LinearLayout card=new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(20),dp(22),dp(20),dp(20));
        card.setBackground(bg(CARD,20));
        page.addView(card,lp());

        TextView cat=label("",12,GOLD,true); card.addView(cat);
        TextView title=label("",24,WHITE,true);
        LinearLayout.LayoutParams titleP=lp(); titleP.topMargin=dp(13); card.addView(title,titleP);
        TextView intro=label("",16,MUTED,false);
        LinearLayout.LayoutParams introP=lp(); introP.topMargin=dp(13); card.addView(intro,introP);
        TextView detail=label("",15,WHITE,false);
        LinearLayout.LayoutParams detailP=lp(); detailP.topMargin=dp(17); card.addView(detail,detailP);
        Button more=new Button(this);
        more.setText("Leggi l'approfondimento"); more.setAllCaps(false);
        more.setTextColor(GOLD); more.setBackground(bg(Color.TRANSPARENT,10));
        LinearLayout.LayoutParams moreP=lp(); moreP.topMargin=dp(10); card.addView(more,moreP);
        more.setOnClickListener(v->{
            boolean visible=detail.getVisibility()!=View.VISIBLE;
            detail.setVisibility(visible?View.VISIBLE:View.GONE);
            more.setText(visible?"Chiudi approfondimento":"Leggi l'approfondimento");
        });
        card.setTag(new View[]{cat,title,intro,detail,more});

        Button next=new Button(this);
        next.setText("Scopri un'altra pillola  →"); next.setAllCaps(false);
        next.setTextSize(16); next.setTypeface(Typeface.DEFAULT,Typeface.BOLD);
        next.setTextColor(BG); next.setBackground(bg(GOLD,16));
        LinearLayout.LayoutParams nextP=lp(); nextP.topMargin=dp(17); page.addView(next,nextP);
        next.setOnClickListener(v->choosePill());

        TextView footer=label("Curiosità gratuite, da portare con te.",12,MUTED,false);
        footer.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams foot=lp(); foot.topMargin=dp(23); page.addView(footer,foot);
    }

    private void choosePill() {
        List<Pill> options=new ArrayList<>();
        for(Pill p:pills) if(category.equals("TUTTE")||p.category.equals(category)) options.add(p);
        if(options.isEmpty()) return;
        Pill selected=options.get(random.nextInt(options.size()));
        if(options.size()>1 && selected==current) selected=options.get((options.indexOf(selected)+1)%options.size());
        current=selected;
        updateCard();
    }

    private void updateCard() {
        if(page==null||current==null) return;
        for(int i=0;i<page.getChildCount();i++) {
            View v=page.getChildAt(i);
            if(v instanceof LinearLayout && v.getTag() instanceof View[]) {
                View[] a=(View[])v.getTag();
                ((TextView)a[0]).setText(current.category);
                ((TextView)a[1]).setText(current.title);
                ((TextView)a[2]).setText(current.intro);
                ((TextView)a[3]).setText(current.detail);
                a[3].setVisibility(View.GONE);
                ((Button)a[4]).setText("Leggi l'approfondimento");
                break;
            }
        }
    }

    private TextView label(String value,int size,int color,boolean bold) {
        TextView t=new TextView(this);
        t.setText(value); t.setTextSize(size); t.setTextColor(color);
        t.setLineSpacing(dp(3),1f);
        if(bold)t.setTypeface(Typeface.DEFAULT,Typeface.BOLD);
        return t;
    }
    private LinearLayout.LayoutParams lp() {
        return new LinearLayout.LayoutParams(-1,-2);
    }
    private GradientDrawable bg(int color,int radius) {
        GradientDrawable d=new GradientDrawable();
        d.setColor(color); d.setCornerRadius(dp(radius)); return d;
    }
    private int dp(int n) {
        return (int)(n*getResources().getDisplayMetrics().density+0.5f);
    }
}
