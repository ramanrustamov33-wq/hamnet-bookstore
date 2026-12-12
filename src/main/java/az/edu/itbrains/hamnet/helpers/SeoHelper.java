package az.edu.itbrains.hamnet.helpers;

public class SeoHelper {
    public  static String createSeoUrl(String name){
        String seoUrl = name.toLowerCase()
                .replace("ə", "e")
                .replace("ü", "u")
                .replace("ö", "o")
                .replace("ğ", "g")
                .replace("ç", "c")
                .replace("ş", "s")
                .replace("ı", "i")
                .replaceAll("[^a-z0-9\\s-]", "")
                .replaceAll("\\s+", "-");




        return seoUrl;
    }
}
