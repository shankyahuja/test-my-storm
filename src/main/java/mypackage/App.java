package mypackage;

import java.util.List;

/**
 * ImmobilienScout24 Property Scanner Bot
 * Scans for available houses for sale in Berlin and shows top 5 based on preferences
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println("==============================================");
        System.out.println("  ImmobilienScout24 Property Scanner Bot");
        System.out.println("  Berlin Property Search");
        System.out.println("==============================================\n");
        
        // Define user preferences
        PropertyPreferences preferences = new PropertyPreferences(
            500000.0,  // Max price: €500,000
            70.0,      // Min living space: 70 m²
            2,         // Min rooms: 2
            "Prenzlauer Berg"  // Preferred area
        );
        
        System.out.println("Your Search Preferences:");
        System.out.println(preferences);
        
        // Scan for properties
        PropertyScanner scanner = new PropertyScanner();
        System.out.println("Scanning ImmobilienScout24 for properties in Berlin...\n");
        List<Property> allProperties = scanner.scanBerlinProperties(50);
        
        // Filter and rank properties
        PropertyFilter filter = new PropertyFilter();
        List<Property> topProperties = filter.getTopProperties(allProperties, preferences, 5);
        
        // Print statistics
        filter.printStatistics(allProperties, topProperties, preferences);
        
        // Display top 5 properties
        System.out.println("=== Top 5 Properties Matching Your Preferences ===\n");
        
        if (topProperties.isEmpty()) {
            System.out.println("No properties found matching your criteria.");
            System.out.println("Try adjusting your preferences (max price, min space, or min rooms).");
        } else {
            int rank = 1;
            for (Property property : topProperties) {
                System.out.println("--- Rank #" + rank + " ---");
                System.out.println(property);
                rank++;
            }
        }
        
        System.out.println("\n==============================================");
        System.out.println("  Search Complete!");
        System.out.println("==============================================");
    }
}
