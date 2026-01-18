package Fertilizersystem;

public abstract class Fertilizer {
    private String cropType;
    private String soilType;

    public Fertilizer(String cropType,String soilType){
        this.cropType=cropType;
        this.soilType=soilType;
    }

    public String getCropType() {
        return cropType;
    }

    public String getSoilType() {
        return soilType;
    }
    public abstract void recommend();
    public abstract void usageInstructions();
}
