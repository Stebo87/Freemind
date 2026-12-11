package it.freemind.app;
import android.content.*;
public class BootReceiver extends BroadcastReceiver {
 @Override public void onReceive(Context context,Intent intent){
  if(Intent.ACTION_BOOT_COMPLETED.equals(intent.getAction())){
   android.content.SharedPreferences p=context.getSharedPreferences("MainActivity",Context.MODE_PRIVATE);
   // Activity preferences use the app's default preference file; restore only when enabled.
   if(p.getBoolean("enabled",false)) MainActivity.scheduleDaily(context,p.getInt("hour",8),p.getInt("minute",0));
  }
 }
}
