package com.mycompany.amstechconstructionadv;

public class Estimation{
    
    public static void displayinfo(Plot obj,User obj1){
    double rateofSector = Operations.getRate(obj);
    String SectorName = obj.getSectorName();
    System.out.println("Name of the Customer:"+obj1.getName());
    System.out.println("Gender of the Customer:"+obj1.getGender());
    System.out.println("SectorName:"+obj.getSectorName());
    System.out.println("area:"+obj.getarea());
    System.out.println("Rate:"+Operations.getRate(obj));
    System.out.println("Registry Tax:"+Operations.getRegistryTax(rateofSector,obj1));
    System.out.println("Green Tax:"+Operations.getGreenTax(rateofSector));
    System.out.println("CGST:"+Operations.getCGST(rateofSector));
    System.out.println("SGST:"+Operations.getSGST(rateofSector));
    System.out.println("Society dev Tax:"+Operations.getSocietyDevelopmentTax(obj));
    System.out.println("Subsidy:"+Operations.getSubsidy(rateofSector));
    System.out.println("Club Membership:"+Operations.getClubMembership(SectorName, obj));
    double totalPayment = Operations.getRate(obj)+ Operations.getRegistryTax(rateofSector,obj1)+ Operations.getGreenTax(rateofSector)+ 
            Operations.getCGST(rateofSector)+Operations.getSGST(rateofSector)+ Operations.getSocietyDevelopmentTax(obj)+Operations.getClubMembership(SectorName, obj)
            -Operations.getSubsidy(rateofSector);
    System.out.println("Total Payment to be Made:"+totalPayment);
    }
    }

