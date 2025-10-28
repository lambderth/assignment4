package com.automation.framework.api;

import com.automation.model.Account;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpDelete;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpPatch;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

/**
 * Salesforce API Client for REST operations
 * Handles account CRUD operations via REST API
 */
public class SalesforceAPIClient {
    
    private final SalesforceSOAPLogin soapLogin;
    private final HttpClient httpClient;
    private final ObjectMapper objectMapper;
    private String baseUrl;
    
    public SalesforceAPIClient() {
        this.soapLogin = new SalesforceSOAPLogin();
        this.httpClient = HttpClients.createDefault();
        this.objectMapper = new ObjectMapper();
    }
    
    /**
     * Initialize API client with SOAP login
     */
    public boolean initialize() {
        if (soapLogin.login()) {
            this.baseUrl = soapLogin.getServerUrl();
            return true;
        }
        return false;
    }
    
    /**
     * Create an account via REST API
     */
    public String createAccount(Account account) {
        try {
            if (!soapLogin.isLoggedIn()) {
                throw new RuntimeException("Not logged in to Salesforce");
            }
            
            String url = baseUrl + "/services/data/v58.0/sobjects/Account/";
            HttpPost httpPost = new HttpPost(url);
            
            // Set headers
            httpPost.setHeader("Authorization", "Bearer " + soapLogin.getSessionId());
            httpPost.setHeader("Content-Type", "application/json");
            
            // Create request body
            Map<String, Object> accountData = new HashMap<>();
            if (account.getAccountName() != null) {
                accountData.put("Name", account.getAccountName());
            }
            if (account.getPhone() != null) {
                accountData.put("Phone", account.getPhone());
            }
            if (account.getWebsite() != null) {
                accountData.put("Website", account.getWebsite());
            }
            if (account.getIndustry() != null) {
                accountData.put("Industry", account.getIndustry());
            }
            if (account.getType() != null) {
                accountData.put("Type", account.getType());
            }
            if (account.getBillingStreet() != null) {
                accountData.put("BillingStreet", account.getBillingStreet());
            }
            if (account.getBillingCity() != null) {
                accountData.put("BillingCity", account.getBillingCity());
            }
            if (account.getBillingState() != null) {
                accountData.put("BillingState", account.getBillingState());
            }
            if (account.getBillingPostalCode() != null) {
                accountData.put("BillingPostalCode", account.getBillingPostalCode());
            }
            if (account.getBillingCountry() != null) {
                accountData.put("BillingCountry", account.getBillingCountry());
            }
            if (account.getDescription() != null) {
                accountData.put("Description", account.getDescription());
            }
            
            String jsonBody = objectMapper.writeValueAsString(accountData);
            httpPost.setEntity(new StringEntity(jsonBody, StandardCharsets.UTF_8));
            
            HttpResponse response = httpClient.execute(httpPost);
            HttpEntity entity = response.getEntity();
            String responseBody = EntityUtils.toString(entity);
            
            if (response.getStatusLine().getStatusCode() == 201) {
                // Parse response to get account ID
                @SuppressWarnings("unchecked")
                Map<String, Object> responseMap = objectMapper.readValue(responseBody, Map.class);
                return (String) responseMap.get("id");
            } else {
                throw new RuntimeException("Failed to create account: " + responseBody);
            }
            
        } catch (Exception e) {
            System.err.println("Error creating account via API: " + e.getMessage());
            throw new RuntimeException("Failed to create account", e);
        }
    }
    
    /**
     * Get an account by ID via REST API
     */
    public Account getAccount(String accountId) {
        try {
            if (!soapLogin.isLoggedIn()) {
                throw new RuntimeException("Not logged in to Salesforce");
            }
            
            String url = baseUrl + "/services/data/v58.0/sobjects/Account/" + accountId;
            HttpGet httpGet = new HttpGet(url);
            
            // Set headers
            httpGet.setHeader("Authorization", "Bearer " + soapLogin.getSessionId());
            httpGet.setHeader("Content-Type", "application/json");
            
            HttpResponse response = httpClient.execute(httpGet);
            HttpEntity entity = response.getEntity();
            String responseBody = EntityUtils.toString(entity);
            
            if (response.getStatusLine().getStatusCode() == 200) {
                @SuppressWarnings("unchecked")
                Map<String, Object> accountData = objectMapper.readValue(responseBody, Map.class);
                return mapToAccount(accountData);
            } else {
                throw new RuntimeException("Failed to get account: " + responseBody);
            }
            
        } catch (Exception e) {
            System.err.println("Error getting account via API: " + e.getMessage());
            throw new RuntimeException("Failed to get account", e);
        }
    }
    
    /**
     * Update an account via REST API
     */
    public boolean updateAccount(String accountId, Account account) {
        try {
            if (!soapLogin.isLoggedIn()) {
                throw new RuntimeException("Not logged in to Salesforce");
            }
            
            String url = baseUrl + "/services/data/v58.0/sobjects/Account/" + accountId;
            HttpPatch httpPatch = new HttpPatch(url);
            
            // Set headers
            httpPatch.setHeader("Authorization", "Bearer " + soapLogin.getSessionId());
            httpPatch.setHeader("Content-Type", "application/json");
            
            // Create request body
            Map<String, Object> accountData = new HashMap<>();
            if (account.getAccountName() != null) {
                accountData.put("Name", account.getAccountName());
            }
            if (account.getPhone() != null) {
                accountData.put("Phone", account.getPhone());
            }
            if (account.getWebsite() != null) {
                accountData.put("Website", account.getWebsite());
            }
            if (account.getIndustry() != null) {
                accountData.put("Industry", account.getIndustry());
            }
            if (account.getType() != null) {
                accountData.put("Type", account.getType());
            }
            if (account.getBillingStreet() != null) {
                accountData.put("BillingStreet", account.getBillingStreet());
            }
            if (account.getBillingCity() != null) {
                accountData.put("BillingCity", account.getBillingCity());
            }
            if (account.getBillingState() != null) {
                accountData.put("BillingState", account.getBillingState());
            }
            if (account.getBillingPostalCode() != null) {
                accountData.put("BillingPostalCode", account.getBillingPostalCode());
            }
            if (account.getBillingCountry() != null) {
                accountData.put("BillingCountry", account.getBillingCountry());
            }
            if (account.getDescription() != null) {
                accountData.put("Description", account.getDescription());
            }
            
            String jsonBody = objectMapper.writeValueAsString(accountData);
            httpPatch.setEntity(new StringEntity(jsonBody, StandardCharsets.UTF_8));
            
            HttpResponse response = httpClient.execute(httpPatch);
            
            return response.getStatusLine().getStatusCode() == 204;
            
        } catch (Exception e) {
            System.err.println("Error updating account via API: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Delete an account via REST API
     */
    public boolean deleteAccount(String accountId) {
        try {
            if (!soapLogin.isLoggedIn()) {
                throw new RuntimeException("Not logged in to Salesforce");
            }
            
            String url = baseUrl + "/services/data/v58.0/sobjects/Account/" + accountId;
            HttpDelete httpDelete = new HttpDelete(url);
            
            // Set headers
            httpDelete.setHeader("Authorization", "Bearer " + soapLogin.getSessionId());
            
            HttpResponse response = httpClient.execute(httpDelete);
            
            return response.getStatusLine().getStatusCode() == 204;
            
        } catch (Exception e) {
            System.err.println("Error deleting account via API: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Search for accounts via SOQL
     */
    public String searchAccounts(String soqlQuery) {
        try {
            if (!soapLogin.isLoggedIn()) {
                throw new RuntimeException("Not logged in to Salesforce");
            }
            
            String url = baseUrl + "/services/data/v58.0/query/?q=" + 
                        java.net.URLEncoder.encode(soqlQuery, StandardCharsets.UTF_8.toString());
            HttpGet httpGet = new HttpGet(url);
            
            // Set headers
            httpGet.setHeader("Authorization", "Bearer " + soapLogin.getSessionId());
            httpGet.setHeader("Content-Type", "application/json");
            
            HttpResponse response = httpClient.execute(httpGet);
            HttpEntity entity = response.getEntity();
            String responseBody = EntityUtils.toString(entity);
            
            if (response.getStatusLine().getStatusCode() == 200) {
                return responseBody;
            } else {
                throw new RuntimeException("Failed to search accounts: " + responseBody);
            }
            
        } catch (Exception e) {
            System.err.println("Error searching accounts via API: " + e.getMessage());
            throw new RuntimeException("Failed to search accounts", e);
        }
    }
    
    /**
     * Map API response to Account object
     */
    private Account mapToAccount(Map<String, Object> accountData) {
        Account account = new Account();
        
        account.setAccountName((String) accountData.get("Name"));
        account.setPhone((String) accountData.get("Phone"));
        account.setWebsite((String) accountData.get("Website"));
        account.setIndustry((String) accountData.get("Industry"));
        account.setType((String) accountData.get("Type"));
        account.setBillingStreet((String) accountData.get("BillingStreet"));
        account.setBillingCity((String) accountData.get("BillingCity"));
        account.setBillingState((String) accountData.get("BillingState"));
        account.setBillingPostalCode((String) accountData.get("BillingPostalCode"));
        account.setBillingCountry((String) accountData.get("BillingCountry"));
        account.setDescription((String) accountData.get("Description"));
        
        return account;
    }
    
    /**
     * Check if API client is initialized
     */
    public boolean isInitialized() {
        return soapLogin.isLoggedIn() && baseUrl != null;
    }
}
