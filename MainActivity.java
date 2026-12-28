package id.simulator.nokia1600;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.*;
import android.view.*;
import android.os.Handler;
import java.text.SimpleDateFormat;
import java.util.*;

public class MainActivity extends Activity {
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().getDecorView().setSystemUiVisibility(
            View.SYSTEM_UI_FLAG_FULLSCREEN | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION |
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
        setContentView(new PhoneView());
    }

    final class PhoneView extends View {
        final Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
        final String[] menu = {"Messages","Contacts","Call register","Settings","Clock","Calculator","Games","Extras"};
        final String[] keypad = {"1","2","3","4","5","6","7","8","9","*","0","#"};
        final String[] subs = {"","ABC","DEF","GHI","JKL","MNO","PQRS","TUV","WXYZ","","+",""};
        final Handler clockHandler = new Handler();
        final Runnable clockTick = new Runnable() { public void run() { if(page.equals("home") || page.equals("clock")) invalidate(); clockHandler.postDelayed(this,1000); } };
        String page="home", notice="", calc="", settingTone="Ringing tone: Nokia";
        int menuIndex=0, settingsIndex=0;
        String currentTitle="";
        PhoneView(){ super(MainActivity.this); setLayerType(View.LAYER_TYPE_SOFTWARE,null); clockHandler.post(clockTick); }

        void fill(Canvas c,int color){ p.setColor(color); p.setStyle(Paint.Style.FILL); }
        void round(Canvas c,float l,float t,float r,float b,int color,float radius){
            fill(c,color); c.drawRoundRect(l,t,r,b,radius,radius,p);
        }
        void text(Canvas c,String s,float x,float y,float size,int color,boolean bold){
            fill(c,color); p.setTextSize(size);
            p.setTypeface(Typeface.create("sans-serif",bold?Typeface.BOLD:Typeface.NORMAL));
            c.drawText(s,x,y,p);
        }
        void center(Canvas c,String s,float x,float y,float size,int color,boolean bold){
            fill(c,color); p.setTextSize(size);
            p.setTypeface(Typeface.create("sans-serif",bold?Typeface.BOLD:Typeface.NORMAL));
            c.drawText(s,x-p.measureText(s)/2,y,p);
        }
        @Override protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            float scale=Math.min(getWidth()/360f,getHeight()/720f);
            canvas.save();
            canvas.translate((getWidth()-360*scale)/2,(getHeight()-720*scale)/2);
            canvas.scale(scale,scale);
            Canvas c=canvas;
            // Body and screen
            round(c,8,5,352,715,0xFF222222,34);
            round(c,17,14,343,706,0xFFB9BBAA,28);
            round(c,137,28,223,35,0xFF333333,5);
            center(c,"NOKIA",180,61,14,0xFF30352B,true);
            round(c,42,82,318,331,0xFF455548,9);
            round(c,49,89,311,324,0xFFD8E3BD,5);
            text(c,"▮▮  NOKIA",59,107,11,0xFF354431,true);
            String time=new SimpleDateFormat("HH:mm",Locale.getDefault()).format(new Date());
            text(c,time,263,107,12,0xFF354431,true);
            drawScreen(c);
            // Soft keys
            center(c,"◀",78,365,22,0xFF242424,true);
            center(c,"OK",180,365,14,0xFF242424,true);
            center(c,"▶",282,365,22,0xFF242424,true);
            // Keypad
            round(c,68,392,292,414,0xFF383838,10);
            for(int r=0;r<4;r++) for(int col=0;col<3;col++){
                int i=r*3+col; float x=62+col*82, y=430+r*61;
                round(c,x,y,x+70,y+49,0xFF303030,17);
                center(c,keypad[i],x+35,y+23,19,0xFFF2F2E9,true);
                center(c,subs[i],x+35,y+39,8,0xFFBFC4B6,false);
            }
            center(c,"Nokia 1600 simulator",180,691,10,0xFF55564D,false);
            canvas.restore();
        }

        void drawScreen(Canvas c) {
            if(page.equals("home")) {
                text(c,"Operator",60,130,11,0xFF52604B,false);
                center(c,new SimpleDateFormat("EEE, dd MMM",Locale.getDefault()).format(new Date()),180,185,18,0xFF263629,true);
                center(c,"Welcome",180,218,14,0xFF263629,false);
                text(c,"Menu",65,307,13,0xFF263629,true);
                text(c,"Names",265,307,13,0xFF263629,true);
            } else if(page.equals("menu")) {
                text(c,"Menu",60,130,16,0xFF263629,true);
                for(int i=0;i<5;i++){
                    int idx=(menuIndex+i)%menu.length;
                    if(i==0) round(c,56,140,304,169,0xFF71845F,3);
                    text(c,menu[idx],68,161+i*31,14,i==0?0xFFFFFFFF:0xFF263629,i==0);
                }
                text(c,(menuIndex+1)+"/"+menu.length,265,307,10,0xFF53604B,false);
            } else if(page.equals("detail")) {
                text(c,currentTitle,60,135,16,0xFF263629,true);
                drawDetail(c);
            } else if(page.equals("calc")) {
                text(c,"Calculator",60,135,15,0xFF263629,true);
                round(c,59,168,301,226,0xFFBAC8A2,4);
                text(c,calc.isEmpty()?"0":calc,67,208,22,0xFF263629,true);
                text(c,"# = calculate   * = clear",60,252,11,0xFF344331,false);
                text(c,"Use keypad to enter digits",60,274,11,0xFF344331,false);
            } else if(page.equals("settings")) {
                text(c,"Settings",60,135,16,0xFF263629,true);
                String[] opts={"Ringing tone","Display","Language","Restore demo"};
                for(int i=0;i<4;i++){
                    if(i==settingsIndex) round(c,57,145+i*34,303,174+i*34,0xFF71845F,3);
                    text(c,opts[i],68,166+i*34,14,i==settingsIndex?0xFFFFFFFF:0xFF263629,i==settingsIndex);
                }
            } else if(page.equals("clock")) {
                text(c,"Clock",60,135,16,0xFF263629,true);
                center(c,new SimpleDateFormat("HH:mm:ss",Locale.getDefault()).format(new Date()),180,205,28,0xFF263629,true);
                center(c,new SimpleDateFormat("EEEE, dd MMMM yyyy",Locale.getDefault()).format(new Date()),180,238,11,0xFF344331,false);
                text(c,"Alarm: off (demo)",60,285,12,0xFF344331,false);
            }
            if(!notice.isEmpty()) text(c,notice,60,311,10,0xFF8A3D2A,true);
            if(page.equals("home") || page.equals("clock")) postInvalidateDelayed(1000);
        }

        void drawDetail(Canvas c) {
            String[] lines;
            switch(currentTitle) {
                case "Messages": lines=new String[]{"Inbox (0)","Sent items (0)","Write message","Demo only - no SMS sent"}; break;
                case "Contacts": lines=new String[]{"No contacts saved","Select Names to return","SIM contacts unavailable"}; break;
                case "Call register": lines=new String[]{"Missed calls: 0","Received calls: 0","Dialled numbers: 0"}; break;
                case "Games": lines=new String[]{"Snake (preview)","Space impact (preview)","Games are demo screens"}; break;
                case "Extras": lines=new String[]{"Converter (coming soon)","Stopwatch (coming soon)","No external services"}; break;
                default: lines=new String[]{"This feature is simulated","No SIM or mobile network","Press OK to return"}; break;
            }
            int y=180;
            for(String line:lines){ text(c,line,60,y,13,0xFF344331,false); y+=28; }
        }

        void openMenuItem() {
            currentTitle=menu[menuIndex];
            notice="";
            if(currentTitle.equals("Calculator")) { page="calc"; calc=""; }
            else if(currentTitle.equals("Settings")) { page="settings"; settingsIndex=0; }
            else if(currentTitle.equals("Clock")) page="clock";
            else page="detail";
            invalidate();
        }
        void softLeft() {
            if(page.equals("home")) page="menu";
            else if(page.equals("menu")) menuIndex=(menuIndex+1)%menu.length;
            else if(page.equals("settings")) settingsIndex=(settingsIndex+1)%4;
            else page="menu";
        }
        void softRight() {
            if(page.equals("home")) { currentTitle="Contacts"; page="detail"; }
            else if(page.equals("menu")) menuIndex=(menuIndex+menu.length-1)%menu.length;
            else if(page.equals("settings")) settingsIndex=(settingsIndex+3)%4;
            else page="home";
        }
        void softOk() {
            if(page.equals("home")) page="menu";
            else if(page.equals("menu")) openMenuItem();
            else if(page.equals("settings")) {
                if(settingsIndex==0) settingTone=settingTone.equals("Ringing tone: Nokia")?"Ringing tone: Classic":"Ringing tone: Nokia";
                notice=settingsIndex==0?settingTone:"Demo setting selected";
            } else { page="home"; notice=""; }
        }
        @Override public boolean onTouchEvent(MotionEvent e) {
            if(e.getAction()!=MotionEvent.ACTION_UP) return true;
            float scale=Math.min(getWidth()/360f,getHeight()/720f);
            float x=(e.getX()-(getWidth()-360*scale)/2)/scale;
            float y=(e.getY()-(getHeight()-720*scale)/2)/scale;
            if(y>280 && y<390) {
                if(x<130) softLeft(); else if(x<230) softOk(); else softRight();
            } else if(y>=420 && y<680) {
                int col=Math.max(0,Math.min(2,(int)((x-62)/82)));
                int row=Math.max(0,Math.min(3,(int)((y-430)/61)));
                int idx=row*3+col;
                if(page.equals("calc")) {
                    if(idx==9) calc=calc.length()>0?calc.substring(0,calc.length()-1):"";
                    else if(idx==11) { notice="Calculator demo"; }
                    else calc+=keypad[idx];
                } else if(page.equals("menu")) {
                    if(idx==10) openMenuItem();
                    else menuIndex=(menuIndex+1)%menu.length;
                } else if(page.equals("settings")) {
                    settingsIndex=(settingsIndex+1)%4;
                } else if(page.equals("home") && idx==10) page="menu";
                else if(page.equals("detail") && idx==11) page="home";
                notice="";
            }
            invalidate(); return true;
        }
    }
}
