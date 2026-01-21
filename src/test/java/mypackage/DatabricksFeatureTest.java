package mypackage;

import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestSuite;
import java.util.Date;

/**
 * Unit tests for DatabricksFeature
 */
public class DatabricksFeatureTest extends TestCase {
    
    public DatabricksFeatureTest(String testName) {
        super(testName);
    }
    
    public static Test suite() {
        return new TestSuite(DatabricksFeatureTest.class);
    }
    
    /**
     * Test feature creation and getters
     */
    public void testFeatureCreation() {
        Date now = new Date();
        DatabricksFeature feature = new DatabricksFeature(
            "Test Feature",
            "ML",
            "Test Description",
            now,
            "1.0"
        );
        
        assertNotNull("Feature should be created", feature);
        assertEquals("Name should match", "Test Feature", feature.getName());
        assertEquals("Category should match", "ML", feature.getCategory());
        assertEquals("Description should match", "Test Description", feature.getDescription());
        assertEquals("Release date should match", now, feature.getReleaseDate());
        assertEquals("Version should match", "1.0", feature.getVersion());
    }
    
    /**
     * Test feature toString method
     */
    public void testFeatureToString() {
        Date now = new Date();
        DatabricksFeature feature = new DatabricksFeature(
            "Test Feature",
            "DATA_ENGINEERING",
            "Test Description",
            now,
            "2.0"
        );
        
        String result = feature.toString();
        assertNotNull("toString should not return null", result);
        assertTrue("Should contain category", result.contains("DATA_ENGINEERING"));
        assertTrue("Should contain name", result.contains("Test Feature"));
        assertTrue("Should contain version", result.contains("2.0"));
        assertTrue("Should contain description", result.contains("Test Description"));
    }
    
    /**
     * Test ML category feature
     */
    public void testMLCategoryFeature() {
        DatabricksFeature feature = new DatabricksFeature(
            "MLflow Integration",
            "ML",
            "MLflow tracking integration",
            new Date(),
            "1.5"
        );
        
        assertEquals("Category should be ML", "ML", feature.getCategory());
    }
    
    /**
     * Test Data Engineering category feature
     */
    public void testDataEngineeringCategoryFeature() {
        DatabricksFeature feature = new DatabricksFeature(
            "Delta Lake",
            "DATA_ENGINEERING",
            "Delta Lake support",
            new Date(),
            "3.0"
        );
        
        assertEquals("Category should be DATA_ENGINEERING", 
                    "DATA_ENGINEERING", feature.getCategory());
    }
}
