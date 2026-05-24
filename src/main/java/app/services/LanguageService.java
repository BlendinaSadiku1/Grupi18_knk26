package app.services;

import app.enums.LanguageType;

import java.util.Locale;
import java.util.MissingResourceException;
import java.util.ResourceBundle;

public class LanguageService {
           private static LanguageType currentLanguage = LanguageType.EN;

           public static void setLanguage(LanguageType language){
               currentLanguage = language;
           }

           public static LanguageType getCurrentLanguage(){
               return currentLanguage;
           }

           public static ResourceBundle getBundle(){
               Locale locale = currentLanguage == LanguageType.SQ ? new Locale("sq") : Locale.ENGLISH;
               return ResourceBundle.getBundle("languages.messages", locale);
           }
           public static String text(String key){
               return text(key,key);
           }
           public static String text(String key, String fallback){
               try{
                   return getBundle().getString(key);
               }catch(MissingResourceException e){
                   return fallback;
               }
           }
}
