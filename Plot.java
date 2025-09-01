package com.mycompany.amstechconstructionadv;

public class Plot {
    private double length ;
    private double width;
    private String SectorName ;
    
    Plot(){
    length = 50 ;
    width = 20;
    SectorName = "A";
    }
    Plot(double length){
    SectorName = "B";
    width = 50;
    this.length=length;
    }
    
    Plot(double length ,double width){
    SectorName = "C";
    this.width=width;
    this.length=length;
    }
    
    
    public double getLength(){
    return length;
    }
   
    public double getWidth(){
    return width;
    }
    public void setSectorName(String SectorName){
    this.SectorName = SectorName ;
    }
    public String getSectorName(){
    return SectorName;
    }
   
    public double getarea(){
    return length*width;
    }
}
