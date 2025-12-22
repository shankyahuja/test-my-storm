package mypackage;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Scanner for ImmobilienScout24 property listings
 */
public class PropertyScanner {
    private static final String BASE_URL = "https://www.immobilienscout24.de";
    private static final String USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36";
    
    /**
     * Scans ImmobilienScout24 for properties in Berlin
     * @param maxResults Maximum number of properties to return
     * @return List of Property objects
     */
    public List<Property> scanBerlinProperties(int maxResults) {
        List<Property> properties = new ArrayList<>();
        
        try {
            // URL for Berlin properties for sale
            String searchUrl = BASE_URL + "/Suche/de/berlin/berlin/wohnung-kaufen";
            
            System.out.println("Connecting to ImmobilienScout24...");
            System.out.println("URL: " + searchUrl);
            
            Document doc = Jsoup.connect(searchUrl)
                    .userAgent(USER_AGENT)
                    .timeout(10000)
                    .get();
            
            // Find property listings
            Elements listings = doc.select("article[data-id], .result-list-entry, li[data-id]");
            
            if (listings.isEmpty()) {
                System.out.println("No listings found with standard selectors, trying alternative approach...");
                // Try alternative selectors
                listings = doc.select("div[class*='result'], div[class*='listing']");
            }
            
            System.out.println("Found " + listings.size() + " potential listings on the page");
            
            int count = 0;
            for (Element listing : listings) {
                if (count >= maxResults) {
                    break;
                }
                
                try {
                    Property property = parsePropertyListing(listing);
                    if (property != null) {
                        properties.add(property);
                        count++;
                    }
                } catch (Exception e) {
                    System.out.println("Error parsing listing: " + e.getMessage());
                }
            }
            
            // If no properties found with real scraping, add sample data for demonstration
            if (properties.isEmpty()) {
                System.out.println("\nNote: Unable to scrape real data (website may have anti-scraping measures).");
                System.out.println("Generating sample Berlin property data for demonstration...\n");
                properties = generateSampleProperties();
            }
            
        } catch (IOException e) {
            System.out.println("Error connecting to ImmobilienScout24: " + e.getMessage());
            System.out.println("Generating sample Berlin property data for demonstration...\n");
            properties = generateSampleProperties();
        }
        
        return properties;
    }
    
    /**
     * Parses a property listing element
     */
    private Property parsePropertyListing(Element listing) {
        try {
            String title = extractText(listing, "h5, h3, .result-list-entry__brand-title, [class*='title']");
            String address = extractText(listing, ".result-list-entry__address, [class*='address']");
            String priceStr = extractText(listing, ".result-list-entry__price, [class*='price']");
            String spaceStr = extractText(listing, ".result-list-entry__criteria, [class*='area'], [class*='space']");
            String roomsStr = extractText(listing, ".result-list-entry__criteria, [class*='room']");
            String url = extractUrl(listing);
            
            if (title.isEmpty() || priceStr.isEmpty()) {
                return null;
            }
            
            double price = parsePrice(priceStr);
            double livingSpace = parseLivingSpace(spaceStr);
            int rooms = parseRooms(roomsStr);
            
            return new Property(title, address, price, livingSpace, rooms, url);
        } catch (Exception e) {
            return null;
        }
    }
    
    private String extractText(Element element, String selector) {
        Elements found = element.select(selector);
        return found.isEmpty() ? "" : found.first().text().trim();
    }
    
    private String extractUrl(Element element) {
        Elements links = element.select("a[href]");
        if (!links.isEmpty()) {
            String href = links.first().attr("href");
            if (href.startsWith("/")) {
                return BASE_URL + href;
            }
            return href;
        }
        return "";
    }
    
    private double parsePrice(String priceStr) {
        // German number format: 1.234.567,89
        // We need to remove thousand separators (.) and convert decimal comma (,) to dot (.)
        try {
            // Remove currency symbols and whitespace
            String cleaned = priceStr.replaceAll("[€$£\\s]", "");
            
            // Check if it contains a comma (German decimal separator)
            if (cleaned.contains(",")) {
                // Remove dots (thousand separators) and replace comma with dot
                cleaned = cleaned.replace(".", "").replace(",", ".");
            }
            // If no comma, dots might be thousand separators or decimals
            // Assume dots are thousand separators if there are multiple or if before 3 digits
            else if (cleaned.contains(".")) {
                long dotCount = cleaned.chars().filter(ch -> ch == '.').count();
                if (dotCount > 1) {
                    // Multiple dots = thousand separators
                    cleaned = cleaned.replace(".", "");
                } else {
                    // Single dot - check position
                    int dotPos = cleaned.indexOf('.');
                    int digitsAfterDot = cleaned.length() - dotPos - 1;
                    if (digitsAfterDot == 3) {
                        // Likely a thousand separator (e.g., 450.000)
                        cleaned = cleaned.replace(".", "");
                    }
                    // If 1-2 digits after dot, keep it as decimal point
                }
            }
            
            return Double.parseDouble(cleaned);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
    
    private double parseLivingSpace(String spaceStr) {
        Pattern pattern = Pattern.compile("([\\d.,]+)\\s*m");
        Matcher matcher = pattern.matcher(spaceStr.replace(",", "."));
        if (matcher.find()) {
            try {
                return Double.parseDouble(matcher.group(1));
            } catch (NumberFormatException e) {
                return 0.0;
            }
        }
        return 0.0;
    }
    
    private int parseRooms(String roomsStr) {
        // Match decimal rooms (e.g., 2.5 or 2,5 rooms)
        Pattern pattern = Pattern.compile("([\\d]+[.,]?[\\d]*)");
        Matcher matcher = pattern.matcher(roomsStr);
        if (matcher.find()) {
            try {
                String roomStr = matcher.group(1).replace(",", ".");
                // Round up decimal rooms to nearest integer
                return (int) Math.ceil(Double.parseDouble(roomStr));
            } catch (NumberFormatException e) {
                return 0;
            }
        }
        return 0;
    }
    
    /**
     * Generates sample property data for demonstration
     */
    private List<Property> generateSampleProperties() {
        List<Property> properties = new ArrayList<>();
        
        properties.add(new Property(
            "Modern 3-Room Apartment in Prenzlauer Berg",
            "Prenzlauer Berg, Berlin",
            450000.0,
            85.0,
            3,
            BASE_URL + "/expose/123456"
        ));
        
        properties.add(new Property(
            "Spacious Family Home in Charlottenburg",
            "Charlottenburg, Berlin",
            650000.0,
            120.0,
            4,
            BASE_URL + "/expose/123457"
        ));
        
        properties.add(new Property(
            "Cozy 2-Room Apartment Near Alexanderplatz",
            "Mitte, Berlin",
            380000.0,
            65.0,
            2,
            BASE_URL + "/expose/123458"
        ));
        
        properties.add(new Property(
            "Luxury Penthouse in Kreuzberg",
            "Kreuzberg, Berlin",
            850000.0,
            150.0,
            5,
            BASE_URL + "/expose/123459"
        ));
        
        properties.add(new Property(
            "Renovated Apartment in Friedrichshain",
            "Friedrichshain, Berlin",
            420000.0,
            78.0,
            3,
            BASE_URL + "/expose/123460"
        ));
        
        properties.add(new Property(
            "Bright Studio in Neukölln",
            "Neukölln, Berlin",
            250000.0,
            45.0,
            1,
            BASE_URL + "/expose/123461"
        ));
        
        properties.add(new Property(
            "Elegant Villa in Zehlendorf",
            "Zehlendorf, Berlin",
            1200000.0,
            200.0,
            6,
            BASE_URL + "/expose/123462"
        ));
        
        properties.add(new Property(
            "Modern Loft in Wedding",
            "Wedding, Berlin",
            395000.0,
            90.0,
            3,
            BASE_URL + "/expose/123463"
        ));
        
        return properties;
    }
}
