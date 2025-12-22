# ImmobilienScout24 Property Scanner Bot

A Java-based bot that scans ImmobilienScout24 for available houses for sale in Berlin and shows the top 5 properties based on your preferences.

## Features

- **Property Scanning**: Scans ImmobilienScout24 for properties in Berlin
- **Intelligent Filtering**: Filters properties based on your preferences:
  - Maximum price
  - Minimum living space
  - Minimum number of rooms
  - Preferred area/neighborhood
- **Smart Ranking**: Ranks properties using a scoring algorithm that considers:
  - Price efficiency (better value for money)
  - Living space (more space is better)
  - Number of rooms
  - Location preference (bonus for preferred areas)
- **Top 5 Results**: Displays the top 5 properties matching your criteria

## Requirements

- Java 8 or higher
- Maven 3.x

## Dependencies

The project uses:
- **JSoup 1.17.2**: For HTML parsing and web scraping
- **Apache HttpClient 4.5.14**: For HTTP requests
- **JUnit 4.13.2**: For unit testing

## Building the Project

```bash
mvn clean compile
```

## Running the Bot

```bash
mvn exec:java -Dexec.mainClass="mypackage.App"
```

## Running Tests

```bash
mvn test
```

## Customizing Preferences

To customize your search preferences, edit the `App.java` file and modify the `PropertyPreferences` object:

```java
PropertyPreferences preferences = new PropertyPreferences(
    500000.0,           // Max price in EUR
    70.0,               // Min living space in m²
    2,                  // Min number of rooms
    "Prenzlauer Berg"   // Preferred area
);
```

## Example Output

```
==============================================
  ImmobilienScout24 Property Scanner Bot
  Berlin Property Search
==============================================

Your Search Preferences:
Preferences:
  Max Price: €500000.00
  Min Living Space: 70.00 m²
  Min Rooms: 2
  Preferred Area: Prenzlauer Berg

Scanning ImmobilienScout24 for properties in Berlin...

=== Property Search Statistics ===
Total properties scanned: 8
Properties matching criteria: 3
Average price of top properties: €421666.67
Average living space: 84.33 m²

=== Top 5 Properties Matching Your Preferences ===

--- Rank #1 ---
Property:
  Title: Modern 3-Room Apartment in Prenzlauer Berg
  Address: Prenzlauer Berg, Berlin
  Price: €450000.00
  Living Space: 85.00 m²
  Rooms: 3
  Score: 25.50
  URL: https://www.immobilienscout24.de/expose/123456

...
```

## Project Structure

```
src/
├── main/
│   └── java/
│       └── mypackage/
│           ├── App.java                    # Main application
│           ├── Property.java               # Property model
│           ├── PropertyPreferences.java    # User preferences model
│           ├── PropertyScanner.java        # Web scraping logic
│           └── PropertyFilter.java         # Filtering and ranking logic
└── test/
    └── java/
        └── mypackage/
            └── AppTest.java                # Unit tests
```

## How It Works

1. **Scanning**: The `PropertyScanner` connects to ImmobilienScout24 and attempts to scrape property listings for Berlin
2. **Parsing**: Each listing is parsed to extract key information (title, address, price, living space, rooms, URL)
3. **Filtering**: The `PropertyFilter` filters properties based on your basic criteria (max price, min space, min rooms)
4. **Scoring**: Each matching property receives a score based on:
   - How far below your maximum price it is (lower price = higher score)
   - How much space it offers beyond your minimum (more space = higher score)
   - Number of rooms above your minimum
   - Whether it's in your preferred area (bonus points)
5. **Ranking**: Properties are sorted by score, and the top 5 are displayed

## Note on Web Scraping

ImmobilienScout24 may have anti-scraping measures in place. If live scraping fails, the bot will generate sample property data for demonstration purposes. The sample data includes realistic Berlin properties across various neighborhoods.

## Future Enhancements

Potential improvements could include:
- Support for multiple cities
- More filtering criteria (balcony, elevator, year built, etc.)
- Save search results to file
- Email notifications for new matching properties
- Integration with ImmobilienScout24 API (if available)
- Price trend analysis
- Neighborhood scoring based on amenities

## License

This project is for educational purposes.
