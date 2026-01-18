package Fertilizersystem;
public class FertilizerServiceImpl implements FertilizerService {

    @Override
    public Fertilizer getRecommendedFertilizer(String cropType, String soilType) {

        if (soilType.equalsIgnoreCase("Sandy")) {
            return new OrganicFertilizer(cropType, soilType);
        }
        else if (soilType.equalsIgnoreCase("Clay") || soilType.equalsIgnoreCase("Black") || soilType.equalsIgnoreCase("Red")) {
            return new ChemicalFertilizer(cropType, soilType);
        }
        else if (soilType.equalsIgnoreCase("Loamy") || soilType.equalsIgnoreCase("Alluvial")) {
            return new MixedFertilizer(cropType, soilType);
        }
        else {
            System.out.println("Unknown soil type. Defaulting to Organic Fertilizer.");
            return new OrganicFertilizer(cropType, soilType);
        }
    }
}
