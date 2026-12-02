import java.util.Scanner;

// Outfit Recommender: asks about the weather, then  follow up
// questions to recommend an outfit.
// else if: weather question | Nested ifs: rainy/sunny | && and ||: snowy
public class OutfitRecommender
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);

        // choice 1: What is the weather?
        System.out.println("What is the weather like today?");
        System.out.println("1) Rainy");
        System.out.println("2) Sunny");
      
         System.out.println("3) Snowy");
        int weather = input.nextInt();

        // weather question: if / else if / else
        if (weather == 1)
        {
            // RAINY PATH
            System.out.println("It's rainy! Is it windy too?");
            System.out.println("1) Yes");
            System.out.println("2) No");
            int windy = input.nextInt();

            if (windy == 1)
            {
                // nested if: windy and rainy
                System.out.println("Windy and rainy. Will you be outside for a long time?");
                System.out.println("1) Yes");
                System.out.println("2) No");
                int outsideLong = input.nextInt();

                if (outsideLong == 1)
                {
                    System.out.println("Wear a hooded waterproof jacket and rain boots. Bring an umbreslla, but be careful with the wind");
                }
                else
                {
                    System.out.println("Wear a light rain jacket and sneakers. You can make a quick dash!");
                }
            }
            else
            {
                // nested if: rainy but calm
                System.out.println("Calm rain. How are you getting around?");
                System.out.println("1) Walking");
                System.out.println("2) Getting a ride");
                int travel = input.nextInt();

                if (travel == 1)
                {
                    System.out.println("Wear a rain jacket and rain boots, and bring an umbrella.");
                }
                else
                {
                    System.out.println("Wear a hoodie and sneakers. Keep an umbrella just in case.");
                }
            }
        }
        else if (weather == 2)
        {
            // SUNNY PATH
            System.out.println("It's sunny! Is it hot or mild?");
            System.out.println("1) Hot");
            System.out.println("2) Mild");
            int temperature = input.nextInt();

            if (temperature == 1)
            {
                // nested if hot and sunny
                System.out.println("Hot day! Where are you spending it?");
                System.out.println("1) Outside");
                System.out.println("2) Inside");
                int place = input.nextInt();

                if (place == 1)
                {
                    System.out.println("Wear shorts, a tshirt, sunglasses, and a hat. Don't forget sunscreen!");
                }
                else
                {
                    System.out.println("Wear shorts and a tshirt. Bring a light sweater/jacket just in case");
                }
            }
            else
            {
                // nested if mild and sunny
                System.out.println("Nice and mild. What are your plans?");
                System.out.println("1) Sports or exercise");
                System.out.println("2) Hanging out with friends");
                System.out.println("3) Chilling at home");
                int plans = input.nextInt();

                if (plans == 1)
                {
                    System.out.println("Wear athletic shorts, a light shirt, and running shoes.");
                }
                else if (plans == 2)
                {
                    System.out.println("Wear jeans, a tshirt, and a light jacket.");
                }
                else
                {
                    System.out.println("Wear comfy sweatpants and a soft tshirt. Wear slides if you go outside.");
                }
            }
        }
        else if (weather == 3)
        {
            //  SNOW PATH
            System.out.println("It's snowy! Is it below freezing?");
            System.out.println("1) Yes");
            System.out.println("2) No");
            int freezing = input.nextInt();

            System.out.println("Will you be outside for a long time?");
            System.out.println("1) Yes");
            System.out.println("2) No");
            int outsideLong = input.nextInt();

            // compound boolean expressions using && and ||
            if (freezing == 1 && outsideLong == 1)
            {
                System.out.println("Wear a heavy winter coat, snow boots, gloves, a scarf, and a beanie.");
            }
            else if (freezing == 1 || outsideLong == 1)
            {
                System.out.println("Wear a warm jacket, boots, and gloves.");
            }
            else
            {
                System.out.println("Wear a sweatshirt, jeans, and waterproof shoes.");
            }
        }
        else
        {
            System.out.println("That is not a choice. Please run the program again and pick 1, 2, or 3.");
        }

        input.close();
    }
}