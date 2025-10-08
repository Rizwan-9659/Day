import java.time.DayOfWeek;
import java.time.format.TextStyle;
import java.util.Locale;
import java.util.Scanner;

public class Language {
    // ANSI color codes
    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String PURPLE = "\u001B[35m";
    public static final String CYAN = "\u001B[36m";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Countries and their locales
        String[] countries = {"India", "Japan", "China", "USA", "UK", "France", "Australia", "Canada", "Brazil", "Russia"};
        Locale[] locales = {
            new Locale("en", "IN"), 
            Locale.JAPAN,           
            Locale.CHINA,          
            Locale.US,              
            Locale.UK,              
            Locale.FRANCE,          
            new Locale("en", "AU"), 
            new Locale("en", "CA"), 
            new Locale("pt", "BR"), 
            new Locale("ru", "RU")  
        };

        // Input day from user
        System.out.print(CYAN + "Enter a day (e.g., Monday, Tuesday...): " + RESET);
        String inputDay = sc.nextLine().trim().toUpperCase();

        DayOfWeek dayOfWeek = null;
        try {
            dayOfWeek = DayOfWeek.valueOf(inputDay.toUpperCase());
        } catch (IllegalArgumentException e) {
            System.out.println(RED + "Invalid day name! Please enter a valid day (e.g., Monday, Tuesday...)" + RESET);
            sc.close();
            return;
        }

        System.out.println(CYAN + "\nDay of Week in Different Languages:\n" + RESET);

        // Display the given day in each country’s language
        for (int i = 0; i < countries.length; i++) {
            String dayTranslated = dayOfWeek.getDisplayName(TextStyle.FULL, locales[i]);

            // Alternate colors
            String color;
            switch (i % 6) {
                case 0: color = RED; break;
                case 1: color = GREEN; break;
                case 2: color = YELLOW; break;
                case 3: color = BLUE; break;
                case 4: color = PURPLE; break;
                case 5: color = CYAN; break;
                default: color = RESET;
            }

            System.out.println(color + countries[i] + ": " + dayTranslated + RESET);
        }

        sc.close();
    }
}
