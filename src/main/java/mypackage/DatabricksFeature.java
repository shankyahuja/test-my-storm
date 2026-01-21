package mypackage;

import java.util.Date;

/**
 * Represents a Databricks feature for data engineering or ML
 */
public class DatabricksFeature {
    private String name;
    private String category;  // "DATA_ENGINEERING" or "ML"
    private String description;
    private Date releaseDate;
    private String version;
    
    public DatabricksFeature(String name, String category, String description, 
                            Date releaseDate, String version) {
        this.name = name;
        this.category = category;
        this.description = description;
        this.releaseDate = releaseDate;
        this.version = version;
    }
    
    // Getters
    public String getName() {
        return name;
    }
    
    public String getCategory() {
        return category;
    }
    
    public String getDescription() {
        return description;
    }
    
    public Date getReleaseDate() {
        return releaseDate;
    }
    
    public String getVersion() {
        return version;
    }
    
    @Override
    public String toString() {
        return String.format("[%s] %s (v%s) - %s\n  Released: %s", 
            category, name, version, description, releaseDate);
    }
}
