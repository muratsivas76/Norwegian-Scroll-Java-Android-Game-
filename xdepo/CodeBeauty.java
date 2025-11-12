import java.io.*;
import java.util.*;

public class CodeBeauty {
    
    public static void removeExtraSpaces(StringBuilder str) {
        StringBuilder result = new StringBuilder();
        int i = 0;
        boolean inString = false;
        boolean inChar = false;
        boolean inComment = false;
        char prevChar = '\0';
        
        while (i < str.length()) {
            char currentChar = str.charAt(i);
            
            // String ve char literal kontrolü
            if (!inComment && !inChar && currentChar == '"' && prevChar != '\\') {
                inString = !inString;
            }
            if (!inComment && !inString && currentChar == '\'' && prevChar != '\\') {
                inChar = !inChar;
            }
            
            // Yorum kontrolü
            if (!inString && !inChar && prevChar == '/' && currentChar == '/') {
                inComment = true;
            }
            
            // String, char veya yorum içindeyse olduğu gibi kopyala
            if (inString || inChar || inComment) {
                result.append(currentChar);
            } else {
                // Normal kod: birden fazla boşluğu tek boşluğa indir
                if (Character.isWhitespace(currentChar)) {
                    if (result.length() > 0 && !Character.isWhitespace(result.charAt(result.length() - 1))) {
                        result.append(' ');
                    }
                    // Diğer boşlukları atla
                    while (i + 1 < str.length() && Character.isWhitespace(str.charAt(i + 1))) {
                        i++;
                    }
                } else {
                    result.append(currentChar);
                }
            }
            
            prevChar = currentChar;
            i++;
        }
        
        str.setLength(0);
        str.append(result);
    }
    
    public static void formatCode(String inputFile, String outputFile) {
        BufferedReader in = null;
        BufferedWriter out = null;
        
        try {
            in = new BufferedReader(new FileReader(inputFile));
            out = new BufferedWriter(new FileWriter(outputFile));
            
            String line;
            int indentLevel = 0;
            
            while ((line = in.readLine()) != null) {
                String trimmedLine = line.trim();
                
                // Boş satırları atla
                if (trimmedLine.isEmpty()) {
                    out.newLine();
                    continue;
                }
                
                StringBuilder lineBuilder = new StringBuilder(trimmedLine);
                removeExtraSpaces(lineBuilder);
                String cleanedLine = lineBuilder.toString();
                
                // } bulunursa önce girintiyi azalt
                if (cleanedLine.contains("}")) {
                    indentLevel--;
                    if (indentLevel < 0) indentLevel = 0;
                }
                
                // Girintiyi yaz
                for (int i = 0; i < indentLevel * 2; i++) {
                    out.write(" ");
                }
                
                // Satırı yaz
                out.write(cleanedLine);
                out.newLine();
                
                // { bulunursa sonra girintiyi artır
                if (cleanedLine.contains("{")) {
                    indentLevel++;
                }
            }
            
        } catch (IOException e) {
            System.out.println("Dosya işleme hatası: " + e.getMessage());
        } finally {
            try {
                if (in != null) in.close();
                if (out != null) out.close();
            } catch (IOException e) {
                System.out.println("Dosya kapatma hatası: " + e.getMessage());
            }
        }
    }
    
    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Kullanım: java CodeBeauty <girdi_dosyası> <çıktı_dosyası>");
            System.out.println("Örnek: java CodeBeauty file.java xfile.java");
            return;
        }
        
        String inputFile = args[0];
        String outputFile = args[1];
        
        System.out.println("Dosya işleniyor: " + inputFile + " -> " + outputFile);
        formatCode(inputFile, outputFile);
        System.out.println("İşlem tamamlandı!");
    }
    
}

/**
 javac -source 1.8 -target 1.8 -sourcepath . -cp . -g:none -proc:none -nowarn -O -d . CodeBeauty.java
 
 java CodeBeauty File.java xFile.java
 */
