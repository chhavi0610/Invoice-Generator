package com.mycompany.amstechconstructionadv;
 
public class PunctuationCount {
    public static void main(String[] args) {
        String s = "THIS is a mix of characters and logic ";
        s=s.toLowerCase();
        int count = s.length();
        for(int i = 0 ;i<s.length();i++){
            int unicode = (int)s.charAt(i);
        if(unicode >=97 && unicode <=122 || unicode>=48 && unicode <=57 || unicode==32){
        count--;
        }
        }
        System.out.println("punctuation count "+count);
    }
   
}
