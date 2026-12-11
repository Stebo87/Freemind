package it.freemind.app;
import android.app.*;
import android.content.*;
import android.os.Build;
public class DailyNotificationReceiver extends BroadcastReceiver {
 @Override public void onReceive(Context context,Intent intent){
  String channel="freemind_daily";
  if(Build.VERSION.SDK_INT>=26){NotificationChannel c=new NotificationChannel(channel,"Pillola quotidiana",NotificationManager.IMPORTANCE_DEFAULT);((NotificationManager)context.getSystemService(Context.NOTIFICATION_SERVICE)).createNotificationChannel(c);}
  Intent open=new Intent(context,MainActivity.class);
  PendingIntent pi=PendingIntent.getActivity(context,0,open,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);
  Notification.Builder builder=Build.VERSION.SDK_INT>=26?new Notification.Builder(context,channel):new Notification.Builder(context);
  Notification n=builder.setSmallIcon(android.R.drawable.ic_dialog_info).setContentTitle("La tua pillola FreeMind è pronta").setContentText("Apri FreeMind e scopri qualcosa di nuovo.").setContentIntent(pi).setAutoCancel(true).build();
  ((NotificationManager)context.getSystemService(Context.NOTIFICATION_SERVICE)).notify(101,n);
 }
}
