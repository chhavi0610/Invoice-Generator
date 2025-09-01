package com.mycompany.amstechconstructionadv;
public class Operations
{
    public static double getRate(Plot obj){
    if(obj.getSectorName().equalsIgnoreCase("A")){
    return Rate.RateOfSectorA*obj.getarea();
    }
    else if(obj.getSectorName()=="B"){
    return Rate.RateOfSectorB*obj.getarea();
    }else if(obj.getSectorName()=="C"){
    return Rate.RateOfSectorC*obj.getarea();
    }
    return -1;
   }
 
    public static double getRegistryTax(double rateofSector,User obj1){
    if(obj1.getGender().equalsIgnoreCase("M")){return (Rate.RegistryForMale*rateofSector)/100;
    }
    else if (obj1.getGender().equalsIgnoreCase("F")){
    return (Rate.RegistryForFemale*rateofSector)/100;
    }return -1;
    }
    
    public static double getGreenTax(double rateofSector){
    return (Rate.GreenTax*rateofSector)/100;
    }
    
    public static double getClubMembership(String SectorName,Plot obj){
    if(SectorName.equalsIgnoreCase("A")){
    return Rate.ClubMembership*Rate.maxYear;
    }else if(SectorName.equalsIgnoreCase("B")){
    return Rate.ClubMembership*Rate.maxYear;
    }if(SectorName.equalsIgnoreCase("C")){
    return 0;
    }
    else {
    return -1;
    }
  
    }
    
    public  static double getSocietyDevelopmentTax(Plot obj){
    if(obj.getSectorName().equalsIgnoreCase("A")){
    return Rate.SocietyDevTaxForSectorA;
    }else if(obj.getSectorName().equalsIgnoreCase("B")){
    return Rate.SocietyDevTaxForSectorB;
    }else if(obj.getSectorName().equalsIgnoreCase("C")){
    return Rate.SocietyDevTaxForSectorC;
    }
    return -1;
    }
    public static double getSubsidy(double rateofSector){
    if (rateofSector > Rate.SubsidyCriteria){
    return Rate.Subsidy;
    }
    return 0;
    }
   
    public static double getCGST(double rateofSector){
    return rateofSector*Rate.CGST;
    }
   
    public static double getSGST(double rateofSector){
    return rateofSector*Rate.SGST;
    }
    
 }
   
