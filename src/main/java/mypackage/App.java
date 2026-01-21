package mypackage;

import java.util.List;

/**
 * Databricks Feature Update Agent Application
 * This application provides regular updates on latest Databricks features
 * and generates test scripts to evaluate them
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println("Databricks Feature Update Agent\n");
        
        // Initialize the agent
        DatabricksFeatureAgent agent = new DatabricksFeatureAgent();
        
        // Display the update report
        System.out.println(agent.generateUpdateReport());
        
        // Generate test scripts for all features
        System.out.println("\n\nGENERATING TEST SCRIPTS...\n");
        System.out.println(agent.generateAllTestScripts());
        
        // Example: Get specific category features
        System.out.println("\n\nDATA ENGINEERING FEATURES ONLY:");
        System.out.println("================================");
        List<DatabricksFeature> deFeatures = agent.getDataEngineeringFeatures();
        for (DatabricksFeature feature : deFeatures) {
            System.out.println("- " + feature.getName());
        }
        
        System.out.println("\n\nML FEATURES ONLY:");
        System.out.println("=================");
        List<DatabricksFeature> mlFeatures = agent.getMLFeatures();
        for (DatabricksFeature feature : mlFeatures) {
            System.out.println("- " + feature.getName());
        }
    }
}
