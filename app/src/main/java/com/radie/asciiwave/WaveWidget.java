package com.radie.asciiwave;
import android.app.*; import android.appwidget.*; import android.content.*; import android.widget.*;
public class WaveWidget extends AppWidgetProvider {
 public void onUpdate(Context c, AppWidgetManager m, int[] ids) {
  for(int id:ids){ RemoteViews v=new RemoteViews(c.getPackageName(),R.layout.widget);
   Intent i=new Intent(c,SettingsActivity.class); PendingIntent p=PendingIntent.getActivity(c,0,i,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);
   v.setOnClickPendingIntent(R.id.bars,p); m.updateAppWidget(id,v);
  }
 }
 static void render(Context c,String s,int color){ AppWidgetManager m=AppWidgetManager.getInstance(c);
  ComponentName n=new ComponentName(c,WaveWidget.class); int[] ids=m.getAppWidgetIds(n);
  for(int id:ids){RemoteViews v=new RemoteViews(c.getPackageName(),R.layout.widget);v.setTextViewText(R.id.bars,s);v.setTextColor(R.id.bars,color);m.updateAppWidget(id,v);}
 }
}