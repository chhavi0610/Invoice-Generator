
package com.mycompany.amstechconstructionadv;

public class Validation {
    public static boolean ValidateLength(double length,String SectorName){
    if(SectorName.equalsIgnoreCase("B")){
    return length>=Limits.MinLengthSectorB && length<=Limits.MaxLengthSectorB;
    }
    else if (SectorName.equalsIgnoreCase("C")){
    return length>=Limits.MinLengthSectorC && length<=Limits.MaxLengthSectorC;
    }
    return false;
    }
    
    public static boolean ValidateWidth(double width,String SectorName){
  
    if (SectorName.equalsIgnoreCase("C")){
    return width>=Limits.MinWidthSectorC && width<= Limits.MaxwidthSectorC;
    }
    return false;
    }
}
