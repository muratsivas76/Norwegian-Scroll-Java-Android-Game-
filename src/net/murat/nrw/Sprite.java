package net.murat.nrw;

import android.graphics.Canvas;
import android.graphics.Paint;

import android.media.MediaPlayer;

final
public class Sprite
extends Object
implements java.io.Serializable
{
  
  private int wdth=900;
  private final int tdth=700;
  
private boolean[] foundLetters;

  private String pt="";
  private String tr="";

  private MediaPlayer mpVoz=null;

  private final int YCOORD=270;
  private final int TCOORD=170;
  
  private final int INCR=40;
  
  private boolean end=false;
    
  protected Sprite ()
  {
    super ();
    
    this.wdth=500;	
    this.pt="Shablon Testing...";	
	this.mpVoz=null;
  }
  
  public Sprite (int xxc, String xpt, String xtr, MediaPlayer xmpVoz)
  {
    super ();
    
    this.wdth=xxc;
    this.pt=xpt;
    this.tr=xtr;
	this.mpVoz=xmpVoz;
  }
  
  protected Object clone ()
  {
    return null;
  }
  
  public void setEnd (boolean endigo)
  {
  this.end=endigo;
  }
  
public boolean[] getFoundLetters() {
return foundLetters;
}
 
public void setFoundLetters(boolean[] foundLetters) {
  this.foundLetters = foundLetters;
}
 
  public String toString ()
  {
    return pt;
  }
  
  public String getPT ()
  {
    return pt;
  }
  
  public String getTR ()
  {
    return tr;
  }
  
  public void render (Canvas canvas, Paint g2d)
  {
	wdth -= INCR;
	
    canvas.drawText (pt, wdth, YCOORD, g2d);
    canvas.drawText (tr, tdth, TCOORD, g2d);

    if (end) {
      return;
    }

	if (wdth < 50)
	{
		playSound ();
		end=true;
	}
  }
  
  protected final void playSound ()
  {
	  if (mpVoz != null)
	  {
		  try
		  {
			mpVoz.prepare ();
			mpVoz.start ();			
		  }
		  catch (java.io.IOException ioe)
		  {}
	  }
  }
  
  public boolean isEnd ()
  {
    return end;
  }
  
}
