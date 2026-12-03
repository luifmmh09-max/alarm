package com.alarma.infernal;
import android.content.*;
public class AlarmReceiver extends BroadcastReceiver {
 public void onReceive(Context c,Intent i){c.startForegroundService(new Intent(c,AlarmService.class));}
}