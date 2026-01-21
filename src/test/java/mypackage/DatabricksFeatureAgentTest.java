package mypackage;

import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestSuite;
import java.util.List;

/**
 * Unit tests for DatabricksFeatureAgent
 */
public class DatabricksFeatureAgentTest extends TestCase {
    
    private DatabricksFeatureAgent agent;
    
    public DatabricksFeatureAgentTest(String testName) {
        super(testName);
    }
    
    public static Test suite() {
        return new TestSuite(DatabricksFeatureAgentTest.class);
    }
    
    protected void setUp() {
        agent = new DatabricksFeatureAgent();
    }
    
    /**
     * Test that agent initializes with features
     */
    public void testAgentInitialization() {
        assertNotNull("Agent should be initialized", agent);
        List<DatabricksFeature> features = agent.getAllFeatures();
        assertNotNull("Features list should not be null", features);
        assertTrue("Should have at least one feature", features.size() > 0);
    }
    
    /**
     * Test getting all features
     */
    public void testGetAllFeatures() {
        List<DatabricksFeature> features = agent.getAllFeatures();
        assertTrue("Should have multiple features", features.size() >= 3);
    }
    
    /**
     * Test getting data engineering features
     */
    public void testGetDataEngineeringFeatures() {
        List<DatabricksFeature> deFeatures = agent.getDataEngineeringFeatures();
        assertNotNull("DE features should not be null", deFeatures);
        assertTrue("Should have data engineering features", deFeatures.size() > 0);
        
        for (DatabricksFeature feature : deFeatures) {
            assertEquals("All features should be DATA_ENGINEERING category", 
                        "DATA_ENGINEERING", feature.getCategory());
        }
    }
    
    /**
     * Test getting ML features
     */
    public void testGetMLFeatures() {
        List<DatabricksFeature> mlFeatures = agent.getMLFeatures();
        assertNotNull("ML features should not be null", mlFeatures);
        assertTrue("Should have ML features", mlFeatures.size() > 0);
        
        for (DatabricksFeature feature : mlFeatures) {
            assertEquals("All features should be ML category", 
                        "ML", feature.getCategory());
        }
    }
    
    /**
     * Test update report generation
     */
    public void testGenerateUpdateReport() {
        String report = agent.generateUpdateReport();
        assertNotNull("Report should not be null", report);
        assertTrue("Report should contain header", 
                  report.contains("DATABRICKS LATEST FEATURES UPDATE"));
        assertTrue("Report should contain data engineering section", 
                  report.contains("DATA ENGINEERING FEATURES"));
        assertTrue("Report should contain ML section", 
                  report.contains("MACHINE LEARNING FEATURES"));
    }
    
    /**
     * Test test script generation for a single feature
     */
    public void testGenerateTestScript() {
        List<DatabricksFeature> features = agent.getAllFeatures();
        assertTrue("Should have features to test", features.size() > 0);
        
        DatabricksFeature feature = features.get(0);
        String script = agent.generateTestScript(feature);
        
        assertNotNull("Test script should not be null", script);
        assertTrue("Script should contain feature name", 
                  script.contains(feature.getName()));
        assertTrue("Script should contain test code", 
                  script.length() > 100);
    }
    
    /**
     * Test test script generation for all features
     */
    public void testGenerateAllTestScripts() {
        String allScripts = agent.generateAllTestScripts();
        assertNotNull("All test scripts should not be null", allScripts);
        assertTrue("Should contain header", 
                  allScripts.contains("TEST SCRIPTS FOR ALL DATABRICKS FEATURES"));
        assertTrue("Should be substantial content", allScripts.length() > 500);
    }
    
    /**
     * Test data engineering test script contains relevant imports
     */
    public void testDataEngineeringScriptContent() {
        List<DatabricksFeature> deFeatures = agent.getDataEngineeringFeatures();
        assertTrue("Should have DE features", deFeatures.size() > 0);
        
        String script = agent.generateTestScript(deFeatures.get(0));
        assertTrue("Should contain PySpark import", 
                  script.contains("pyspark") || script.contains("spark"));
    }
    
    /**
     * Test ML test script contains relevant imports
     */
    public void testMLScriptContent() {
        List<DatabricksFeature> mlFeatures = agent.getMLFeatures();
        assertTrue("Should have ML features", mlFeatures.size() > 0);
        
        String script = agent.generateTestScript(mlFeatures.get(0));
        assertTrue("Should contain ML-related imports", 
                  script.contains("import") && 
                  (script.contains("mlflow") || script.contains("sklearn") || 
                   script.contains("pandas") || script.contains("numpy")));
    }
}
