
package com.mycompany.amstechconstructionadv;

public class User {
    private String name;
    static String Gender;
   
    User(String name, String Gender){
    this.name=name;
    this.Gender = Gender;
    }
   
    public String getName (){
    return name;
    }
    public String getGender (){
    return Gender;
    }
  
    
}
