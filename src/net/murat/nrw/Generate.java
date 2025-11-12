package net.murat.nrw;

import android.graphics.Rect;

import android.content.res.AssetFileDescriptor;
import android.content.Context;

import android.media.MediaPlayer;

//Nested
import net.murat.palavras.*;

final
public class Generate
extends Object
implements java.io.Serializable
{
  
  private Generate ()
  {
    super ();
  }
  
  protected Object clone ()
  {
    return null;
  }
  
  public String toString ()
  {
    return "Generate Sprites.";
  }
  
  protected static final Sprite [] generateSprites (Context context, int count, int scrwidth, int scrheight)
  {
    java.util.Random random=new java.util.Random ();
    
    String [][] palabras=null;
    
    int next=random.nextInt (10);
    
    if (next == 0x0000)
    {
      palabras=Palavras00.palavras;
    }
    else if (next == 0x0001)
    {
      palabras=Palavras01.palavras;
    }
    else if (next == 0x0002)
    {
      palabras=Palavras02.palavras;
    }
    else if (next == 0x0003)
    {
      palabras=Palavras03.palavras;
    }
    else if (next == 0x0004)
    {
      palabras=Palavras04.palavras;
    }
    else if (next == 0x0005)
    {
      palabras=Palavras05.palavras;
    }
    else if (next == 0x0006)
    {
      palabras=Palavras06.palavras;
    }
    else if (next == 0x0007)
    {
      palabras=Palavras07.palavras;
    }
    else if (next == 0x0008)
    {
      palabras=Palavras08.palavras;
    }
    else if (next == 0x0009)
    {
      palabras=Palavras09.palavras;
    }
    else
    {
      palabras=Palavras00.palavras;
    }
    
    final int len=palabras.length;
    
    String [] wordes=null;
    
    Sprite [] mysprites=new Sprite [count];
    
    final int IX=0x0000;//pt
    final int IY=0x0001;//tr
    
	Sprite msprite=null;
	
	MediaPlayer mpSound=null;
	
    for (int i=0x0000; i<count; i++)
    {
      next=random.nextInt (len);
      
      wordes=palabras [next];
	  
	  mpSound=getSoundPlayer (context, wordes [IX]);
	  
      msprite=new Sprite (scrwidth, wordes [IX], wordes [IY], mpSound);
      mysprites [i]=msprite;
    }
    
    return mysprites;
  }//end of generateSprites
  
  //mpSound=getSoundPlayer (wordes [IX]);
  private static final MediaPlayer getSoundPlayer (Context context, String wxpt)
  {
	final MediaPlayer ptPlayer=new MediaPlayer ();
	
	final String VOICE="voices/";
	final String MP3EXT=".mp3";
  
    final String SOUNDNAME=(VOICE+(replaceActualWord(wxpt))+MP3EXT);
	
	try 
	{
        AssetFileDescriptor descriptor=(context.getAssets()).openFd (SOUNDNAME);
        ptPlayer.setDataSource (descriptor.getFileDescriptor(), descriptor.getStartOffset(), descriptor.getLength());
        descriptor.close();

        ptPlayer.setVolume(1F, 1F);
        ptPlayer.setLooping(false);
	} 
	catch (java.io.IOException ioe) 
	{ return null; }
	
	return ptPlayer;  
  }
  
  protected static final MediaPlayer [] generatePlayers (Context context, int idGun, int idError)
  {
    MediaPlayer [] mplayers=new MediaPlayer [0x0002];
    
    // // //
    try
    {
      MediaPlayer mp=MediaPlayer.create (context, idGun);
      mplayers [0]=mp;
    }
    catch (Exception e)
    {
      mplayers [0]=null;
    }
    finally
      {}
    
    // // //
    try
    {
      MediaPlayer mp=MediaPlayer.create (context, idError);
      mplayers [1]=mp;
    }
    catch (Exception e)
    {
      mplayers [1]=null;
    }
    finally
      {}
    
    return mplayers;
  }//end of getPlayers
  
  /**
  public Rect (int left,
  int top,
  int right,
  int bottom)
   */
  protected static final Rect [] generateRectangles (int width, int height)
  {
    // Tüm harfler için rectangle'lar oluştur - daha küçük klavye
    final int ROWS = 3;
    final int COLS = 9;
    final int TOTAL_BUTTONS = 27;
    
    Rect [] rectes = new Rect [TOTAL_BUTTONS];
    
    // Klavye ekranın alt %60'ında başlasın
    int keyboardStartY = (int)(height * 0.4F);
    int keyboardHeight = height - keyboardStartY;
    
    int buttonWidth = width / COLS;
    int buttonHeight = keyboardHeight / ROWS;
    
    for (int i = 0; i < TOTAL_BUTTONS; i++)
    {
      int row = i / COLS;
      int col = i % COLS;
      
      int left = col * buttonWidth + 5;
      int top = keyboardStartY + (row * buttonHeight) + 5;
      int right = left + buttonWidth - 10;
      int bottom = top + buttonHeight - 10;
      
      rectes[i] = new Rect(left, top, right, bottom);
    }
    
    return rectes;
  }
  
  public static final String replaceActualWord (String wordx)
  {
    String word=wordx.toLowerCase ();
    
	word=word.replaceAll ("\u00E0", "a");
    word=word.replaceAll ("\u00E1", "a");
	word=word.replaceAll ("\u00E2", "a");
    word=word.replaceAll ("\u00E3", "a");
	word=word.replaceAll ("\u00E7", "c");
	word=word.replaceAll ("\u00E8", "e");
    word=word.replaceAll ("\u00E9", "e");
	word=word.replaceAll ("\u00EA", "e");
	word=word.replaceAll ("\u00ED", "i");
	word=word.replaceAll ("\u00EE", "i");
	
    word=word.replaceAll ("\u00F2", "o");
    word=word.replaceAll ("\u00F3", "o");
    word=word.replaceAll ("\u00F4", "o");
    word=word.replaceAll ("\u00F5", "o");
	word=word.replaceAll ("\u00F6", "o");
	word=word.replaceAll ("\u00FA", "u");
    word=word.replaceAll ("\u00FB", "u");
	word=word.replaceAll ("\u00FC", "u");
    
	word=word.replaceAll ("\u00C6", "ae");
	word=word.replaceAll ("\u00E6", "ae");
	word=word.replaceAll ("\u00D8", "o");
	word=word.replaceAll ("\u00F8", "o");
	word=word.replaceAll ("\u00C5", "a");
	word=word.replaceAll ("\u00E5", "a");
    
	word=word.replaceAll ("\u0130", "i");
	word=word.replaceAll ("\u0131", "i");
	word=word.replaceAll ("\u011F", "g");
	word=word.replaceAll ("\u015F", "s");

    word=word.replaceAll (" ", "_");
    return word;
  }
  
}
