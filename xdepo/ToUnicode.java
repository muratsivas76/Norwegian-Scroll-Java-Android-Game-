import java.io.*;
import java.nio.charset.StandardCharsets;
import java.text.Normalizer;

public class ToUnicode {
    
    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Kullanım: java ToUnicode <kaynak_dosya> <hedef_dosya>");
            System.exit(1);
        }
        
        String sourceFile = args[0];
        String destFile = args[1];
        
        try {
            convertToUnicode(sourceFile, destFile);
            System.out.println("Dönüştürme tamamlandı: " + destFile);
        } catch (IOException e) {
            System.err.println("Hata oluştu: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private static void convertToUnicode(String sourcePath, String destPath) throws IOException {
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(sourcePath), StandardCharsets.UTF_8));
             BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(destPath), StandardCharsets.UTF_8))) {
            
            String line;
            while ((line = reader.readLine()) != null) {
                String convertedLine = convertLineToUnicode(line);
                writer.write("\t\tpsdict.println (\""+convertedLine+"\");");
                writer.newLine();
            }
        }
    }
    
    private static String convertLineToUnicode(String line) {
        StringBuilder result = new StringBuilder();
        
        for (char c : line.toCharArray()) {
            if (isBasicLatin(c)) {
                result.append(c);
            } else {
                result.append(unicodeEscape(c));
            }
        }
        
        return result.toString();
    }
    
    private static boolean isBasicLatin(char c) {
        // İngiliz alfabesindeki temel Latin karakterleri (0-127 ASCII + bazı ek karakterler)
        return (c >= 32 && c <= 126) || c == '\t' || c == '\n' || c == '\r';
    }
    
    private static String unicodeEscape(char c) {
        return String.format("\\u%04X", (int) c);
    }
    
    // Alternatif metod: Normalizasyon yaparak önce karakterleri temizleyebilirsin
    private static String normalizeAndConvert(String text) {
        // Önce Unicode normalizasyonu yap (isteğe bağlı)
        String normalized = Normalizer.normalize(text, Normalizer.Form.NFC);
        return convertLineToUnicode(normalized);
    }
    
}
