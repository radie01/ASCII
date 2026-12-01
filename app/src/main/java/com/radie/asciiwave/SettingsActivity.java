package com.radie.asciiwave;
import android.app.*; import android.os.*; import android.view.*; import android.widget.*; import android.graphics.Color; import android.media.audiofx.Visualizer;
public class SettingsActivity extends Activity {
 Visualizer visualizer; TextView preview; EditText symbol; SeekBar gain; int color=Color.GREEN; boolean active=false;
 public void onCreate(Bundle b){super.onCreate(b);
  LinearLayout l=new LinearLayout(this);l.setOrientation(1);l.setPadding(20,20,20,20);
  TextView title=new TextView(this);title.setText("ASCII Wave • Widget");title.setTextSize(24);l.addView(title);
  preview=new TextView(this);preview.setText("▁ ▂ ▄ ▆ ▇ ▆ ▄ ▂ ▁");preview.setTextSize(22);preview.setTextColor(color);preview.setTypeface(android.graphics.Typeface.MONOSPACE);l.addView(preview);
  symbol=new EditText(this);symbol.setHint("Символ (█ по умолчанию)");symbol.setText("█");l.addView(symbol);
  gain=new SeekBar(this);gain.setMax(100);gain.setProgress(50);l.addView(gain);
  Button green=new Button(this);green.setText("Зелёный");green.setOnClickListener(v->{color=Color.GREEN;preview.setTextColor(color);});l.addView(green);
  Button cyan=new Button(this);cyan.setText("Голубой");cyan.setOnClickListener(v->{color=Color.CYAN;preview.setTextColor(color);});l.addView(cyan);
  Button mag=new Button(this);mag.setText("Пурпурный");mag.setOnClickListener(v->{color=Color.MAGENTA;preview.setTextColor(color);});l.addView(mag);
  Button start=new Button(this);start.setText("Начать визуализацию");start.setOnClickListener(v->start());l.addView(start);
  Button stop=new Button(this);stop.setText("Остановить");stop.setOnClickListener(v->stop());l.addView(stop);
  setContentView(l);
 }
 void start(){ if(checkSelfPermission("android.permission.RECORD_AUDIO")!=0){requestPermissions(new String[]{"android.permission.RECORD_AUDIO"},7);return;}
 try{visualizer=new Visualizer(0);visualizer.setCaptureSize(Visualizer.getCaptureSizeRange()[1]);visualizer.setDataCaptureListener(new Visualizer.OnDataCaptureListener(){
 public void onWaveFormDataCapture(Visualizer v,byte[] d,int rate){update(d);} public void onFftDataCapture(Visualizer v,byte[] d,int rate){}
 },Visualizer.getMaxCaptureRate()/2,true,false);visualizer.setEnabled(true);active=true;}catch(Exception e){Toast.makeText(this,"Visualizer недоступен: "+e.getMessage(),Toast.LENGTH_LONG).show();}
 }
 void update(byte[] d){String s=symbol.getText().toString();if(s.isEmpty())s="█";int n=24;StringBuilder b=new StringBuilder();for(int i=0;i<n;i++){int idx=i*d.length/n;int val=(d[idx]&255)-128;int h=Math.max(0,Math.min(7,(int)(Math.abs(val)*gain.getProgress()/100.0/5)));b.append(s.repeat(Math.max(1,h))).append(' ');}final String out=b.toString();runOnUiThread(()->{preview.setText(out);WaveWidget.render(this,out,color);});}
 void stop(){active=false;if(visualizer!=null){try{visualizer.setEnabled(false);visualizer.release();}catch(Exception e){}visualizer=null;}WaveWidget.render(this,"ASCII WAVE\nStopped",color);}
 protected void onDestroy(){stop();super.onDestroy();}
}