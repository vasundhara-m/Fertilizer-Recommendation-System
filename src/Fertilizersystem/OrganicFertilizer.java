package Fertilizersystem;

public class OrganicFertilizer extends Fertilizer {

    public OrganicFertilizer(String cropType, String soilType) {
        super(cropType, soilType);
    }

    @Override
    public void recommend() {
        System.out.println("Soil Type        : " + getSoilType());
        System.out.println("Fertilizer Type  : Organic");
        System.out.println("Recommended      : Compost, Vermicompost");
    }

    @Override
    public void usageInstructions() {
        System.out.println("- Apply 2–3 kg per acre");
        System.out.println("- Improves soil structure");
    }
}

