package net.murat.nrw;

import android.app.Activity;

import android.content.Context;

import android.os.Bundle;

import android.graphics.Point;

import android.util.DisplayMetrics;

import android.view.Display;
import android.view.inputmethod.InputMethodManager;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.WindowMetrics;

//Nested
import net.murat.palavras.*;

public class Nrw
extends Activity
{
  
  private ScenePanel panel=null;
  
  public void onCreate (Bundle paramBundle)
  {
    super.onCreate (paramBundle);
    requestWindowFeature(Window.FEATURE_NO_TITLE);
    
    getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
    
    Display dd = getWindowManager().getDefaultDisplay();
    
    Point sizep = new Point();
    dd.getSize(sizep);//screen x, y //sizep.x=width, sizep.y=height
    
    panel = new ScenePanel(this, sizep);
    setContentView(panel);
  }//oncreate end
  protected void onStop()
  {
    super.onStop();
    
    if (panel != null) panel.pause();
  }
  
  protected void onResume()
  {
    super.onResume();
    
    if (panel != null) panel.resume ();
  }
  
  protected void onPause()
  {
    super.onPause();
    
    if (panel != null) panel.pause ();
  }
  
  protected void onDestroy ()
  {
    super.onDestroy ();
    
    android.os.Process.killProcess (android.os.Process.myPid ());
    
    finishAffinity ();
    
    System.exit (0x0000);
  }
  
}//class end
