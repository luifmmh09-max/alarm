package com.alarma.infernal;
import android.app.*;import android.content.*;import android.media.*;import android.os.*;
public class AlarmService extends Service {
 MediaPlayer player; Handler handler=new Handler(Looper.getMainLooper());
 public IBinder onBind(Intent i){return null;}
 public int onStartCommand(Intent i,int flags,int id){
 android.content.SharedPreferences p=getSharedPreferences("alarm",0);
 p.edit().putBoolean("ringing",true).putBoolean("armed",false).apply();
 NotificationManager nm=getSystemService(NotificationManager.class);
 NotificationChannel ch=new NotificationChannel("alarm","Alarma activa",NotificationManager.IMPORTANCE_HIGH);ch.setSound(null,null);nm.createNotificationChannel(ch);
 Intent a=new Intent(this,MainActivity.class).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK|Intent.FLAG_ACTIVITY_CLEAR_TOP);
 PendingIntent pi=PendingIntent.getActivity(this,3,a,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);
 Notification n=new Notification.Builder(this,"alarm").setSmallIcon(android.R.drawable.ic_lock_idle_alarm).setContentTitle("¡Despierta!").setContentText("Introduce tu contraseña para apagar la alarma").setCategory(Notification.CATEGORY_ALARM).setContentIntent(pi).setFullScreenIntent(pi,true).setOngoing(true).build();startForeground(1,n);
 if(player!=null){player.release();player=null;}
 int[] sounds={R.raw.vuvuzela,R.raw.sirena,R.raw.bocina,R.raw.mezcla};
 try{player=MediaPlayer.create(this,sounds[Math.max(0,Math.min(3,p.getInt("sound",0)))],new AudioAttributes.Builder().setUsage(AudioAttributes.USAGE_ALARM).setContentType(AudioAttributes.CONTENT_TYPE_MUSIC).build(),0);
 player.setWakeMode(this,PowerManager.PARTIAL_WAKE_LOCK);player.setLooping(true);player.setVolume(.55f,.55f);player.start();}catch(Exception e){stopSelf();return START_NOT_STICKY;}
 handler.removeCallbacksAndMessages(null);handler.postDelayed(()->stopSelf(),300000);return START_NOT_STICKY;}
 public void onDestroy(){handler.removeCallbacksAndMessages(null);if(player!=null){player.release();player=null;}getSharedPreferences("alarm",0).edit().putBoolean("ringing",false).apply();super.onDestroy();}
}