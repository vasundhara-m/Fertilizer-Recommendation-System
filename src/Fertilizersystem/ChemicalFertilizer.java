package Fertilizersystem;
public class ChemicalFertilizer extends Fertilizer {

    public ChemicalFertilizer(String cropType, String soilType) {
        super(cropType, soilType);
    }

    @Override
    public void recommend() {
        System.out.println("Soil Type        : " + getSoilType());
        System.out.println("Fertilizer Type  : Chemical");

        if (getSoilType().equalsIgnoreCase("Black")) {
            System.out.println("Recommended: Urea (Nitrogen rich)");
        }
        else if (getSoilType().equalsIgnoreCase("Red")) {
            System.out.println("Recommended: Super Phosphate");
        }
        else {
            System.out.println("Recommended: Urea, DAP");
        }
    }

    @Override
    public void usageInstructions() {
        System.out.println("Apply based on soil test report");
        System.out.println("Avoid excess usage");
    }
}
