import java.io.*;
import java.text.Collator;
import java.util.Arrays;
import java.util.Locale;
import java.util.Vector;

public class ReplaceAB {

		private static final void replace() throws IOException {
			//File src = new File("tr_no_dict.txt");
			File src = new File("no_tr_dict.txt");
			File dst = new File("test.txt");
			
			InputStream fis = new FileInputStream(src);
			Reader isr = new InputStreamReader(fis, "UTF-8");
			BufferedReader br = new BufferedReader(isr);
			
			OutputStream fos = new FileOutputStream(dst);
			PrintStream ps = new PrintStream(fos, true, "UTF-8");
			
			final Vector<String> vec = new Vector<String>();
			
			String[] strs = null;
			String a = "";
			String b = "";
			String res = "";
			String line = null;
			int index = -1;
			final String NOKTAS = ":";
			
			while ( (line = br.readLine()) != null) {
				line = line.trim();
				index = line.indexOf(NOKTAS);
				if (index < 0) continue;
				
				strs = line.split(NOKTAS);
				if (strs == null) continue;
				
				if (strs.length < 2) continue;
				
				a = strs[0];
				b = strs[1];
				
				//ps.println(b+NOKTAS+a);
				//vec.add(b+NOKTAS+a);
				res = a+NOKTAS+b;
				
				if (vec.contains(res) == false) vec.add(res);
			}
			
			br.close();
			isr.close();
			fis.close();
			
			final int size = vec.size();
			
			String[] array = new String[size];
			
			for (int i = 0; i < size; i++) {
				array[i] = vec.get(i);
			}
			
			Locale norwegianLocale = new Locale("nb", "NO"); 
			Collator collator = Collator.getInstance(norwegianLocale);
			Arrays.sort(array, collator);
			
			final int len = array.length;
			
			for (int i = 0; i < len; i++) {
				ps.println(array[i]);
			}
			
			ps.flush();
			ps.close();
			fos.flush();
			fos.close();
			
			System.out.println("Done: " + src.getName() + " --> " + dst.getName());
			
			return;
		}
		
		public static final void main(final String[] args) {
			try {
				replace();
				return;
			} catch (IOException ioe) {
				ioe.printStackTrace();
				System.exit(-1);
			}
		}
		
}
