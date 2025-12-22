package mypackage;

import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestSuite;

import java.util.ArrayList;
import java.util.List;

/**
 * Unit tests for Property Scanner Bot
 */
public class AppTest extends TestCase
{
    /**
     * Create the test case
     *
     * @param testName name of the test case
     */
    public AppTest( String testName )
    {
        super( testName );
    }

    /**
     * @return the suite of tests being tested
     */
    public static Test suite()
    {
        return new TestSuite( AppTest.class );
    }

    /**
     * Test Property model
     */
    public void testPropertyModel()
    {
        Property property = new Property(
            "Test Property",
            "Test Address",
            300000.0,
            80.0,
            3,
            "http://test.url"
        );
        
        assertEquals("Test Property", property.getTitle());
        assertEquals("Test Address", property.getAddress());
        assertEquals(300000.0, property.getPrice(), 0.01);
        assertEquals(80.0, property.getLivingSpace(), 0.01);
        assertEquals(3, property.getRooms());
        assertEquals("http://test.url", property.getUrl());
        
        property.setScore(75.5);
        assertEquals(75.5, property.getScore(), 0.01);
    }
    
    /**
     * Test PropertyPreferences model
     */
    public void testPropertyPreferences()
    {
        PropertyPreferences prefs = new PropertyPreferences(
            500000.0,
            70.0,
            2,
            "Mitte"
        );
        
        assertEquals(500000.0, prefs.getMaxPrice(), 0.01);
        assertEquals(70.0, prefs.getMinLivingSpace(), 0.01);
        assertEquals(2, prefs.getMinRooms());
        assertEquals("Mitte", prefs.getPreferredArea());
    }
    
    /**
     * Test PropertyScanner generates sample properties
     */
    public void testPropertyScanner()
    {
        PropertyScanner scanner = new PropertyScanner();
        List<Property> properties = scanner.scanBerlinProperties(10);
        
        assertNotNull(properties);
        assertTrue("Should return at least some properties", properties.size() > 0);
        
        // Verify first property has required fields
        Property first = properties.get(0);
        assertNotNull(first.getTitle());
        assertNotNull(first.getAddress());
        assertTrue(first.getPrice() > 0);
        assertTrue(first.getLivingSpace() > 0);
        assertTrue(first.getRooms() > 0);
    }
    
    /**
     * Test PropertyFilter basic filtering
     */
    public void testPropertyFilterBasicFiltering()
    {
        PropertyFilter filter = new PropertyFilter();
        PropertyPreferences prefs = new PropertyPreferences(
            400000.0,  // Max price
            60.0,      // Min space
            2,         // Min rooms
            "Berlin"
        );
        
        List<Property> properties = new ArrayList<>();
        properties.add(new Property("Property 1", "Berlin", 350000.0, 80.0, 3, "url1"));
        properties.add(new Property("Property 2", "Berlin", 500000.0, 100.0, 4, "url2")); // Too expensive
        properties.add(new Property("Property 3", "Berlin", 300000.0, 50.0, 2, "url3")); // Too small
        properties.add(new Property("Property 4", "Berlin", 380000.0, 70.0, 1, "url4")); // Not enough rooms
        properties.add(new Property("Property 5", "Berlin", 390000.0, 90.0, 3, "url5"));
        
        List<Property> filtered = filter.getTopProperties(properties, prefs, 5);
        
        assertEquals("Should return 2 matching properties", 2, filtered.size());
        
        // Verify filtered properties meet criteria
        for (Property p : filtered) {
            assertTrue(p.getPrice() <= prefs.getMaxPrice());
            assertTrue(p.getLivingSpace() >= prefs.getMinLivingSpace());
            assertTrue(p.getRooms() >= prefs.getMinRooms());
        }
    }
    
    /**
     * Test PropertyFilter ranking by score
     */
    public void testPropertyFilterRanking()
    {
        PropertyFilter filter = new PropertyFilter();
        PropertyPreferences prefs = new PropertyPreferences(
            500000.0,
            70.0,
            2,
            "Prenzlauer Berg"
        );
        
        List<Property> properties = new ArrayList<>();
        properties.add(new Property("Property 1", "Kreuzberg, Berlin", 400000.0, 80.0, 3, "url1"));
        properties.add(new Property("Property 2", "Prenzlauer Berg, Berlin", 420000.0, 85.0, 3, "url2")); // Preferred area
        properties.add(new Property("Property 3", "Mitte, Berlin", 380000.0, 75.0, 2, "url3"));
        
        List<Property> filtered = filter.getTopProperties(properties, prefs, 3);
        
        assertEquals(3, filtered.size());
        
        // The property in preferred area should rank higher
        assertEquals("Prenzlauer Berg, Berlin", filtered.get(0).getAddress());
        assertTrue(filtered.get(0).getScore() > filtered.get(1).getScore());
    }
    
    /**
     * Test PropertyFilter returns correct number of results
     */
    public void testPropertyFilterTopN()
    {
        PropertyFilter filter = new PropertyFilter();
        PropertyPreferences prefs = new PropertyPreferences(
            600000.0,
            50.0,
            1,
            "Berlin"
        );
        
        List<Property> properties = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            properties.add(new Property(
                "Property " + i, 
                "Berlin", 
                300000.0 + i * 10000, 
                60.0 + i * 5, 
                2, 
                "url" + i
            ));
        }
        
        List<Property> top5 = filter.getTopProperties(properties, prefs, 5);
        assertEquals("Should return exactly 5 properties", 5, top5.size());
        
        List<Property> top3 = filter.getTopProperties(properties, prefs, 3);
        assertEquals("Should return exactly 3 properties", 3, top3.size());
    }
    
    /**
     * Test PropertyFilter with no matching properties
     */
    public void testPropertyFilterNoMatches()
    {
        PropertyFilter filter = new PropertyFilter();
        PropertyPreferences prefs = new PropertyPreferences(
            100000.0,  // Very low budget
            200.0,     // Very large space requirement
            5,         // Many rooms
            "Berlin"
        );
        
        List<Property> properties = new ArrayList<>();
        properties.add(new Property("Property 1", "Berlin", 350000.0, 80.0, 3, "url1"));
        properties.add(new Property("Property 2", "Berlin", 400000.0, 100.0, 4, "url2"));
        
        List<Property> filtered = filter.getTopProperties(properties, prefs, 5);
        
        assertEquals("Should return no matching properties", 0, filtered.size());
    }
    
    /**
     * Test PropertyFilter with zero max price (edge case)
     */
    public void testPropertyFilterZeroMaxPrice()
    {
        PropertyFilter filter = new PropertyFilter();
        PropertyPreferences prefs = new PropertyPreferences(
            0.0,       // Zero max price
            50.0,
            1,
            "Berlin"
        );
        
        List<Property> properties = new ArrayList<>();
        properties.add(new Property("Property 1", "Berlin", 350000.0, 80.0, 3, "url1"));
        
        List<Property> filtered = filter.getTopProperties(properties, prefs, 5);
        
        // Should handle zero max price gracefully (no matches expected since price > 0)
        assertEquals("Should return no matching properties", 0, filtered.size());
    }
}

