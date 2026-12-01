import java.util.Scanner;

public class OutfitRecommender {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Outfit Recommender ===");
        System.out.print("What is the weather outside? (sunny / rainy): ");
        String weather = scanner.nextLine().trim();
        
        // Day 1: Weather question and sunny/rainy branches using Java conditionals
        if (weather.equals("sunny")) {
            System.out.println("It's sunny out!");
            System.out.println("Recommendation: Wear sunglasses, a t-shirt, and shorts.");
        } else if (weather.equals("rainy")) {
            System.out.println("It's rainy out!");
            System.out.println("Recommendation: Bring an umbrella and wear a waterproof jacket.");
        } else {
            System.out.println("Weather not recognized. Please enter sunny or rainy.");
        }
        
        scanner.close();
    }
}