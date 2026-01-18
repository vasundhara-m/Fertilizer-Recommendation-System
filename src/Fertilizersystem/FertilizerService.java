package Fertilizersystem;
public interface FertilizerService {
    Fertilizer getRecommendedFertilizer(String cropType, String soilType);
}
