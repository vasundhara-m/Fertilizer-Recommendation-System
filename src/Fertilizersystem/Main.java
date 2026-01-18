package Fertilizersystem;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        FertilizerService service = new FertilizerServiceImpl();

        System.out.println(" Fertilizer Recommendation System ");

        System.out.print("Enter Crop Type : ");
        String crop = sc.nextLine();

        System.out.print("Enter Soil Type (Sandy/Clay/Loamy/Black/Red/Alluvial): ");
        String soil = sc.nextLine();


        Fertilizer fertilizer = service.getRecommendedFertilizer(crop, soil);
        fertilizer.recommend();
        fertilizer.usageInstructions();

        sc.close();
    }
}
