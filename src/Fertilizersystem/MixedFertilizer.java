package Fertilizersystem;

public class MixedFertilizer extends Fertilizer {

    public MixedFertilizer(String cropType, String soilType) {
        super(cropType, soilType);
    }

    @Override
    public void recommend() {
        System.out.println("Soil Type        : " + getSoilType());
        System.out.println("Fertilizer Type  : Mixed");
        System.out.println("Recommended      : Organic + Balanced NPK");
    }

    @Override
    public void usageInstructions() {
        System.out.println("- Apply organic fertilizer first");
        System.out.println("- Follow with NPK in small quantity");
    }
}

