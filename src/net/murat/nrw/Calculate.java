package net.murat.nrw;

import android.graphics.Paint;
import android.graphics.Rect;

final
public class Calculate
extends Object
implements java.io.Serializable
{
  
  private Paint g2d;
  private char letter;
  private Rect rect;
  
  private int pxcoord=0;
  private int pycoord=0;
  
  public Calculate ()
  {
    super ();
  }
  
  public Calculate (Paint xg2d, char xletter, Rect xrect)
  {
    super ();
    
    this.g2d=xg2d;
    this.letter=xletter;
    this.rect=xrect;
  }
  
  public void calc (int module)
  {
    Rect bounds=new Rect ();
    g2d.getTextBounds (new char []{letter}, 0, 1, bounds);
    int w=bounds.width ();
    int h=bounds.height ();
    
    int wmiddle=(w/2);
    int hmiddle=(h/2);
    int smiddle=((rect.right)-(rect.left))/2;
    
    pxcoord=((rect.left)+(smiddle-wmiddle));
    
    int kmiddle=((rect.bottom)-(rect.top))/2;
    
    if (module == 0)
    {
      pycoord=((rect.top)+(kmiddle)-(hmiddle));
    }
    else if (module == 1)
    {
      pycoord=((rect.top)+(kmiddle)+(hmiddle));
    }
    else
    {
      pycoord=0;
    }
    
    return;
  }
  
  public void calc (int module, String ifade)
  {
    Rect bounds=new Rect ();
    g2d.getTextBounds (ifade, 0, (ifade.length ()), bounds);
    int w=bounds.width ();
    int h=bounds.height ();
    
    int wmiddle=(w/2);
    int hmiddle=(h/2);
    int smiddle=((rect.right)-(rect.left))/2;
    
    pxcoord=((rect.left)+(smiddle-wmiddle));
    
    int kmiddle=((rect.bottom)-(rect.top))/2;
    
    if (module == 0)
    {
      pycoord=((rect.top)+(kmiddle)-(hmiddle));
    }
    else if (module == 1)
    {
      pycoord=((rect.top)+(kmiddle)+(hmiddle));
    }
    else
    {
      pycoord=0;
    }
    
    return;
  }
  
  public void setPaint (Paint p)
  {
    g2d=p;
  }
  
  public void setLetter (char l)
  {
    letter=l;
  }
  
  public void setRectangle (Rect r)
  {
    rect=r;
  }
  
  public int getXCoord ()
  {
    return pxcoord;
  }
  
  public int getYCoord ()
  {
    return pycoord;
  }
  
  public String toString ()
  {
    return "Calculate";
  }
  
}
