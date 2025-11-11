package com.demo.sqlsolver;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;
import org.json.JSONObject;

@Component
public class StartupRunner implements CommandLineRunner {

    @Override
    public void run(String... args) throws Exception {
        
        RestTemplate restTemplate = new RestTemplate();
        
        try {
            // Step 1: Generate Webhook
            System.out.println("🚀 Sending request to generate webhook...");
            
            String generateUrl = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";
            
            JSONObject requestBody = new JSONObject();
            requestBody.put("name", "John Doe");
            requestBody.put("regNo", "REG12347");
            requestBody.put("email", "john@example.com");
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<String> entity = new HttpEntity<>(requestBody.toString(), headers);
            
            ResponseEntity<String> response = restTemplate.postForEntity(generateUrl, entity, String.class);
            System.out.println("✅ Webhook Response: " + response.getBody());
            
            // Step 2: Extract token and webhook URL
            JSONObject json = new JSONObject(response.getBody());
            String accessToken = json.getString("accessToken");
            String webhookUrl = json.getString("webhook");
            
            System.out.println("🔑 Access Token: " + accessToken);
            System.out.println("🌐 Webhook URL: " + webhookUrl);
            
            // Step 3: Prepare SQL solution
            // REG12347 ends in 47 (odd) → Question 1
            // TODO: Replace with actual SQL after analyzing Question 1
            String finalQuery = "SELECT * FROM Employees WHERE department = 'Sales';";
            
            JSONObject answerBody = new JSONObject();
            answerBody.put("finalQuery", finalQuery);
            
            // Step 4: Submit SQL solution
            HttpHeaders authHeaders = new HttpHeaders();
            authHeaders.setContentType(MediaType.APPLICATION_JSON);
            authHeaders.setBearerAuth(accessToken);
            
            HttpEntity<String> answerEntity = new HttpEntity<>(answerBody.toString(), authHeaders);
            
            System.out.println("📤 Submitting SQL to webhook...");
            
            ResponseEntity<String> submitResponse = restTemplate.postForEntity(webhookUrl, answerEntity, String.class);
            System.out.println("🎯 Submission Response: " + submitResponse.getBody());
            System.out.println("✨ Process completed successfully!");
            
        } catch (Exception e) {
            System.err.println("❌ Error occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }
}