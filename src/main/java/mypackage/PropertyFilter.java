package mypackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Filters and ranks properties based on user preferences
 */
public class PropertyFilter {
    
    /**
     * Filters and ranks properties based on preferences
     * @param properties List of properties to filter
     * @param preferences User preferences
     * @param topN Number of top properties to return
     * @return List of top N properties ranked by score
     */
    public List<Property> getTopProperties(List<Property> properties, PropertyPreferences preferences, int topN) {
        List<Property> filtered = new ArrayList<>();
        
        // Filter properties that meet basic criteria
        for (Property property : properties) {
            if (meetsBasicCriteria(property, preferences)) {
                // Calculate score based on preferences
                double score = calculateScore(property, preferences);
                property.setScore(score);
                filtered.add(property);
            }
        }
        
        // Sort by score in descending order
        Collections.sort(filtered, new Comparator<Property>() {
            @Override
            public int compare(Property p1, Property p2) {
                return Double.compare(p2.getScore(), p1.getScore());
            }
        });
        
        // Return top N properties
        int limit = Math.min(topN, filtered.size());
        return filtered.subList(0, limit);
    }
    
    /**
     * Checks if property meets basic criteria
     */
    private boolean meetsBasicCriteria(Property property, PropertyPreferences preferences) {
        // Must be within price range
        if (property.getPrice() > preferences.getMaxPrice()) {
            return false;
        }
        
        // Must have minimum living space
        if (property.getLivingSpace() < preferences.getMinLivingSpace()) {
            return false;
        }
        
        // Must have minimum number of rooms
        if (property.getRooms() < preferences.getMinRooms()) {
            return false;
        }
        
        return true;
    }
    
    /**
     * Calculates a score for a property based on preferences
     * Higher score is better
     */
    private double calculateScore(Property property, PropertyPreferences preferences) {
        double score = 0.0;
        
        // Price score (lower price is better, within budget)
        // Properties closer to budget ceiling get lower score
        double priceRatio = property.getPrice() / preferences.getMaxPrice();
        double priceScore = (1.0 - priceRatio) * 40.0; // Max 40 points
        score += priceScore;
        
        // Living space score (more space is better)
        double spaceExcess = property.getLivingSpace() - preferences.getMinLivingSpace();
        double spaceScore = Math.min(spaceExcess / 10.0, 30.0); // Max 30 points
        score += spaceScore;
        
        // Rooms score (more rooms is better)
        int roomsExcess = property.getRooms() - preferences.getMinRooms();
        double roomsScore = Math.min(roomsExcess * 5.0, 15.0); // Max 15 points
        score += roomsScore;
        
        // Area preference score
        String preferredArea = preferences.getPreferredArea().toLowerCase();
        String propertyAddress = property.getAddress().toLowerCase();
        if (propertyAddress.contains(preferredArea)) {
            score += 15.0; // Bonus 15 points for preferred area
        }
        
        return score;
    }
    
    /**
     * Prints property statistics
     */
    public void printStatistics(List<Property> allProperties, List<Property> topProperties, PropertyPreferences preferences) {
        System.out.println("\n=== Property Search Statistics ===");
        System.out.println("Total properties scanned: " + allProperties.size());
        System.out.println("Properties matching criteria: " + topProperties.size());
        
        if (!topProperties.isEmpty()) {
            double avgPrice = topProperties.stream()
                .mapToDouble(Property::getPrice)
                .average()
                .orElse(0.0);
            
            double avgSpace = topProperties.stream()
                .mapToDouble(Property::getLivingSpace)
                .average()
                .orElse(0.0);
            
            System.out.println(String.format("Average price of top properties: €%.2f", avgPrice));
            System.out.println(String.format("Average living space: %.2f m²", avgSpace));
        }
        System.out.println();
    }
}
