import java.io.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Vector;

final
public class ToUnicode
extends Object
implements Serializable
{

  private ToUnicode ()
  {
	super ();
  }
  
  protected Object clone ()
  {
	return null;
  }
  
  public String toString ()
  {
	return "ToUnicode";
  }
  
  final 
  private static String convertedUnicode (String input) 
  {
        StringBuffer msb=new StringBuffer ();
        
        final int len=input.length ();
        char chr='v';
        int cht=0x0000;
		
        for (int i=0; i<len; i++)
        {
    	    chr=input.charAt (i);
			cht=(int)chr;
			
			if (cht == 92)
			{
			  continue;	
			}
			
    	    if (cht == 32)
    	    {
    		msb.append (chr);
    		continue;
    	    }
    	    
			if ((cht == 34) || (cht == 39))
    	    {
			msb.append ("\\");
    		msb.append (chr);
    		continue;
    	    }
			
    	    if ((cht >= 33) && (cht <= 122))
    	    {
    		msb.append (chr);
    		continue;
    	    }
    	    
    	    StringBuffer sb=new StringBuffer ("\\u");
        
    	    String str=String.format("%04x", cht);
    	    str=str.toUpperCase ();
        
    	    sb.append (str);
        
    	    str=sb.toString ();
    	    msb.append (str);
        }
        
        return (msb.toString ());
  }
  
  final
  private static boolean usage (final String [] args)
  {
	if (args.length < 4)
	{
		System.out.println ("\nUsage:\n\tjava ToUnicode [<packageName>] [<max_count>] [<srcFile>] [<dstFile>]\n");
		System.out.println ("\nExample:\n\tjava ToUnicode net.murat.scrollpt 1000 dictXxYy.txt Words.java\n");
		
		return false;
	}
	
	return true;
  }
  
  protected static final String replaceActualWord (String wordx)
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

    word=word.replaceAll (" ", "_");

    return word;
  }
  
  private static final void generate (String packageName, int max, File src, File dst)
  throws IOException
  {
	  File fsrc=src;
	  InputStream fis=new FileInputStream (fsrc);
	  Reader isr=new InputStreamReader (fis, "UTF-8");
	  BufferedReader br=new BufferedReader (isr);
	  
	  final ArrayList <String> list=new ArrayList <String> ();
	  
	  String line=null;
	  
	  while ( (line=br.readLine ()) != null)
	  {
		  list.add (line);
	  }
	  
	  br.close ();
	  isr.close ();
	  fis.close ();
	  
	  Collections.shuffle (list);
	  
	  final int len=list.size ();
	  
	  final Vector <String> vec=new Vector <String> ();
	  
	  for (int i=0; ((i<len) && (i<max)); i++)
	  {
		  vec.add (list.get (i));
	  }
	  
	  int vsize=vec.size ();
	  
	  String [] PALABRAS=new String [vsize];
	  
	  for (int i=0; i<vsize; i++)
	  {
		  PALABRAS [i]=vec.get (i);
	  }
	  
	  vsize=PALABRAS.length;
	  
	  //java.util.Arrays.sort (PALABRAS);
	  
	  File fdst=dst;
	  OutputStream fos=new FileOutputStream (fdst);
	  PrintStream ps=new PrintStream (fos, true, "UTF-8");
	  
	  int index=(fdst.getName ()).indexOf (".");
	  String clname=(fdst.getName ()).substring (0x0000, index);
	  //////////////
	  ps.println ("package "+packageName+";");
	  ps.println ("");
	  ps.println ("import java.io.Serializable;");
	  ps.println ("");
	  ps.println ("final");
      ps.println ("public class "+clname+"");
      ps.println ("extends Object");
      ps.println ("implements Serializable");
      ps.println ("{");
      ps.println ("");
	  
	  ps.println ("	private static final String [][] prpalavras=new String [][]");
	  ps.println ("	{");
	  
	  final String PRE="/home/muratsivas76/istasyon/group/sound/no/";
	  final String DST="assets/voices/";
	  
	  final String EXT=".mp3";
	  
	  String fyer="";
	  
	  File filk=null, fson=null;
	  
	  int CANCELED=0x0000;
	  
	  for (int i=0; i<vsize; i++)
	  {
		  String [] split=PALABRAS [i].split (":");
		  if (split == null) continue;
		  
		  if (split.length < 2) continue;
		  
          ps.println("\t\t{"+"\""+(convertedUnicode (split [0x0000]))+"\""+", "+"\""+(convertedUnicode (split [0x0001]))+"\""+"},");
	      
		  fyer=replaceActualWord (split [0x0000]);
		  
		  filk=new File (PRE+fyer+EXT);
		  fson=new File (DST+filk.getName ());
		  
		  if (filk.exists () == false) 
		  {
			  ++CANCELED;
			  continue;
		  }
		  
		  if (fson.exists ()) 
		  {
			  ++CANCELED;
			  continue;
          }
		  
		  copy (filk, fson);
		  
		  System.out.println (""+((i+1)-CANCELED)+"/"+(vsize-CANCELED)+" assets/voices/"+(fson.getName ()));
	  }
	  
	  ps.println ("	};//palavras end");
	  
	  ps.println ("	public static final String [][] palavras=prpalavras;");
	  
	  ps.println ("");
      ps.println ("	private "+clname+" ()");
      ps.println ("	{");
	  ps.println ("		super ();");
      ps.println ("	}");
      ps.println ("");
      ps.println ("	protected Object clone ()");
      ps.println ("	{");
	  ps.println ("		return null;");
      ps.println ("	}");
      ps.println ("");
      ps.println ("	public String toString ()");
      ps.println ("	{");
	  ps.println ("		return \"Words\";");
      ps.println ("	}");
	  ps.println ("");
	  ps.println ("}//class end");
	  ///////////////

	  ps.flush ();
	  ps.close ();
	  fos.flush ();
	  fos.close ();
	  
	  File test=new File (DST);
	  String tfiles []=test.list ();
	  
	  System.out.println ("\n"+(fsrc.getName ())+" --> "+(fdst.getName ())+"\nFiles Copied Count: "+tfiles.length+"\n");
	  
	  return;
  }
  
  final
  private static void copy (File sx, File dx)
  throws IOException
  {
	  InputStream fis=new FileInputStream (sx);
	  
	  OutputStream fos=new FileOutputStream (dx);
	  
	  int MAX=8*1024;
	  
	  byte [] bytes=new  byte [MAX];
	  
	  final int CERO=0x0000;
	  
	  int c=-1;
	  
	  while ( (c=fis.read (bytes, CERO, MAX)) != -1)
	  {
		  fos.write (bytes, CERO, c);
	  }
	  
	  fis.close ();
	  
	  fos.flush ();
	  fos.close ();
	  
	  return;
  }
  
  final
  public static void main (final String [] args)
  {
	if ((usage (args)) == false) System.exit (-1);
	
	String pn=args [0x0000];
	
	int count=1000;
	
	try
	{
		count=Integer.parseInt (args [0x0001]);
		
		if (count > 2000) count=2000;
	}
	catch (NumberFormatException nfe)
	{
		count=1000;
	}
	
	File src=new File (args [0x0002]);
	File dst=new File (args [0x0003]);
	
	try
	{
		generate (pn, count, src, dst);
	}
	catch (IOException ioe)
	{
		ioe.printStackTrace ();
		System.exit (-1);
	}
	
	System.exit (0x0000);
  }
  
}//class end

