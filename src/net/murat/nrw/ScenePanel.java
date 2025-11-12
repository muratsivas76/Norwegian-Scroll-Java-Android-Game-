package net.murat.nrw;

import android.app.Activity;

import android.content.Context;
 
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;

import android.media.MediaPlayer;

import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;

//Nested
import net.murat.palavras.*;

public class ScenePanel
extends SurfaceView
implements SurfaceHolder.Callback, Runnable
{
  
  private Context context;
  
  private Bitmap bimg=null;//bos resim
  private final Canvas bmgcanvas=new Canvas ();//cerceve
  
  private final int CERO=0x0000;
  private final int UNO=0x0001;
  
  private /*final*/ int sleepTime=100;
  
  private final float UNOF=1F;
  
  private int width=UNO;
  private int height=UNO;
  
  private float fwidth=UNOF;
  private float fheight=UNOF;
  
  private final Calculate clc=new Calculate ();
  
  private SurfaceHolder holder=null;
  
  private Activity activity=null;
    
  private boolean playing=false;
  private boolean isEnd=false;
  
  private final int BG=0xFFFFFFFF;
  private final int COLORA=0xFFFF0000;
  
  private final Paint g2d=new Paint ();
  private final Paint b2d=new Paint ();
  private final Paint eg2d=new Paint ();
  
  private Thread thread=null;
  private boolean threadStarted=false;
  
  private RectF rect=new RectF (UNOF, UNOF, UNOF, UNOF);

  private /*static*/ final char [] keysUpper=new char []
  {
    'Q','W','E','R','T','Y','U','I','O','P','A','S','D',
    'F','G','H','J','K','L','Z','X','C','V','B','N','M', '>'
  };
  private final int keysLen=keysUpper.length;
  
  private Sprite [] sprites=null;
  private Sprite sprite=null;
  private int SPRLEN=40;
  private int spritesIndex=-1;
 
  private Rect [] RECTANGLES=null;
  private int rectsLen=CERO;
  
  private MediaPlayer [] mplayers=null;
 
  // Puan sistemi için yeni değişkenler
  private int score = CERO;
  private int lives = 5;
  
  public ScenePanel (Context contxt, Point sizep)
  {
    super (contxt);
    
    this.context=contxt;
    
    activity=(Activity)context;
    
    width=sizep.x;
    height=sizep.y;
    
    fwidth=(float)(width);
    fheight=(float)(height);
    
    bimg = Bitmap.createBitmap (width, height, Bitmap.Config.ARGB_8888);
    //bos resmin ebat ve tipini belirle
    
    bmgcanvas.setBitmap (bimg);//cerceveye resmi yerlestir
    
    holder=getHolder ();
    holder.addCallback (this);
    
    init ();
  }//constructor end
  
  //INIT START
  public void init ()
  {
    Typeface tpf=Typeface.SERIF;
    Typeface xtp=Typeface.create (tpf, Typeface.NORMAL);
    g2d.setTypeface (xtp);
    
    g2d.setTextSize (44F);
    g2d.setStyle (Paint.Style.STROKE);
	g2d.setStrokeWidth (5F);
	g2d.setColor (COLORA);
  
    clc.setPaint (g2d);
    
    //eg2d.setTypeface (xtp);
    eg2d.setTextSize (44F);
	
    b2d.setStyle (Paint.Style.STROKE);
    b2d.setColor (0xFF00DD00);//argb sart. FF:alpha, 00:red, DD:green, 00:blue
    b2d.setStrokeWidth (3F);
    
	// Üstte kelime için boşluk bırak - ekranın %30'u
	rect=new RectF (5F, 10F, fwidth-5F, fheight * 0.3F);
    
    setSprites ();
    
    RECTANGLES=Generate.generateRectangles (width, height);
    rectsLen=RECTANGLES.length;
    
    mplayers=Generate.generatePlayers (context, R.raw.gun, R.raw.error);

    thread=new Thread (this);
  }
  //INIT END
  
  private final void drawx ()
  {
    Canvas canvas=null;
    
    try
    {
      canvas = holder.lockCanvas ();
      
      synchronized (holder)
      {
        if (holder.getSurface ().isValid ())
        {
          paintPantalla (canvas);//boya
        }
      }
    }
    finally
    {
      if (canvas != null)
      {
        holder.unlockCanvasAndPost (canvas);
      }
    }
  }//end drawx
  
  private final void paintPantalla (Canvas canvas)
  {
    render ();
    
    canvas.drawBitmap (bimg, CERO, CERO, b2d);
  }
  
  public void render ()
  { 
    drawOptions ();
    
    if (isEnd)
    {
      bmgcanvas.drawText ("EndOfGame (touch >), Exit and restart please!", 30, 170, eg2d);
    bmgcanvas.drawText ("Score: " + score + " Lives: " + lives, 30, 90, eg2d);
      return;
    }
    
    // Puan ve canları göster
    bmgcanvas.drawText ("Score: " + score + " Lives: " + lives, 30, 90, eg2d);
    
    sprite.render (bmgcanvas, eg2d);
    
    return;
  }
  
  private final void drawOptions ()
  {
	bmgcanvas.drawColor (BG);
    
    bmgcanvas.drawRect (rect, b2d);
	
    for (int i=CERO; i<rectsLen; i++)
    {
      bmgcanvas.drawRect (RECTANGLES [i], g2d);
    }
    char chir='a';
    
    for (int i=CERO; i<keysLen; i++)
    {
      chir=keysUpper [i];
      clc.setLetter (chir);
      clc.setRectangle (RECTANGLES [i]);
      clc.calc (UNO);
      
      bmgcanvas.drawText (Character.toString (chir), clc.getXCoord (), clc.getYCoord (), eg2d);
    }
  }
  
  // Harf kontrol metodu
  private void checkLetter(char pressedChar)
  {
    if (sprite == null) return;
    
    String currentWord = sprite.getPT();
    
    // Generate sınıfındaki harika normalizasyon metodunu kullan
    String normalizedWord = Generate.replaceActualWord(currentWord).toUpperCase();
    String normalizedChar = Generate.replaceActualWord(String.valueOf(pressedChar)).toUpperCase();
    
    // foundLetters dizisini sprite'tan al veya oluştur
    boolean[] foundLetters = sprite.getFoundLetters();
    if (foundLetters == null) {
      foundLetters = new boolean[normalizedWord.length()];
      sprite.setFoundLetters(foundLetters);
    }
    
    if (normalizedWord.contains(normalizedChar))
    {
      // Harfi bulundu olarak işaretle
      for (int j = 0; j < normalizedWord.length(); j++)
      {
        if (normalizedWord.charAt(j) == normalizedChar.charAt(0))
        {
          foundLetters[j] = true;
        }
      }
      
      // Tüm harfler bulundu mu kontrol et
      boolean allFound = true;
      for (int j = 0; j < normalizedWord.length(); j++)
      {
        if (!foundLetters[j])
        {
          allFound = false;
          break;
        }
      }
      
      if (allFound)
      {
        // Tam kelime doğru - 50 puan + silah sesi
        playGun();
        score += 50;
        // Sonraki kelimeye geç
        sprite.playSound();
        sprite.setEnd(true); // Mevcut kelimeyi bitir
      }
      else
      {
        // Sadece harf doğru - 5 puan
        score += 5;
      }
    }
    else
    {
      // Yanlış harf
      playError();
      score -= 5;
      lives--;
      
      if (lives <= CERO)
      {
        isEnd = true;
        drawx ();
      }
    }
  }
  
  public final void setSprites ()
  {
    sprites=Generate.generateSprites (context, SPRLEN, width, height);
    SPRLEN=sprites.length;
    
    sprite=sprites [++spritesIndex];
    
    return;
  }
  
  
  public void pause ()
  {
    drawx ();
  }
  
  public void resume()
  {
    drawx ();
  }
  
  public void startx ()
  {
    if (thread != null)
    {
      if (threadStarted == false)
      {
        playing=true;
        
        thread.start ();
        threadStarted=true;
      }
    }
  }
  
  public void run ()
  {
    while (playing && (!isEnd))
    {
      if ( (sprites == null) || (sprite == null))
      {
        playing=false;
        isEnd=true;
        drawx ();
        
        break;
      } //deger blogu sonu a
      
      if ((sprite.isEnd ()))
      {
		++spritesIndex;
        
        if (spritesIndex > (SPRLEN-1))
        {
          playing=false;
          isEnd=true;
          drawx ();
          
          break;
        }
               
		sprite=sprites [spritesIndex];	
      }//deger blogu sonu b
      
      drawx ();//boya
      sleepx (); //uyu
    }//end of while
    
    stopx ();
  }
  
  public void stopx ()
  {
    if (thread != null)
    {
      try
      {
        thread.interrupt ();
      }
      catch (Exception e)
        {}
    }
  }
  
  private final void sleepx ()
  {
    try
    {
      Thread.sleep (sleepTime); //sleep
    }
    catch (Exception e)
      {}
  }
  
  public boolean onKeyDown (int keyCode, KeyEvent event)
  {
    if (keyCode == KeyEvent.KEYCODE_BACK)
    {
      stopx ();
      
      if (activity != null)
      {
        activity.finish ();
		return true;
	  }
    }
    
    return false;
  }
  
  private final void playError ()
  {
    if (mplayers [UNO] != null)
    {
      mplayers [UNO].seekTo (CERO);
      mplayers [UNO].start ();
    }
  }
  
  private final void playGun ()
  {
    if (mplayers [CERO] != null)
    {
      mplayers [CERO].seekTo (CERO);
      mplayers [CERO].start ();
    }
  }

  //@Override
  public boolean onTouchEvent (MotionEvent evt)
  {
    if ((evt.getAction ()) != MotionEvent.ACTION_DOWN) return false;
    
    int x=(int)(evt.getX ());
    int y=(int)(evt.getY ());
    
    // TÜM butonları kontrol et
    for (int i = CERO; i < rectsLen; i++)
    {
      if (RECTANGLES [i].contains (x, y))
      {
        char pressedChar = keysUpper [i];
        if (pressedChar == '>')
        {
          if (activity != null)
          {
            activity.finish ();
            return true;
          }
        }
        if (isEnd) continue;

        checkLetter(pressedChar);
        return true;
      }
    }
	
    return true;
  }
  
  //@Override
  public void surfaceChanged (SurfaceHolder holder, int format,
  int width, int height)
  {}
  
  //@Override
  public void surfaceCreated (SurfaceHolder holder)
  {
    startx ();
    //drawx ();
  }
  
  //@Override
  public void surfaceDestroyed (SurfaceHolder holder)
  {}
  
}
