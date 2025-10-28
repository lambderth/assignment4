package com.automation.framework.api;

import com.automation.framework.config.ConfigReader;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;

/**
 * Salesforce SOAP Login implementation
 * Handles authentication without UI interaction
 */
public class SalesforceSOAPLogin {
    
    private static final String SALESFORCE_LOGIN_URL = "https://login.salesforce.com/services/Soap/u/58.0";
    private static final String SALESFORCE_SANDBOX_LOGIN_URL = "https://test.salesforce.com/services/Soap/u/58.0";
    
    private String sessionId;
    private String serverUrl;
    private String userId;
    private String organizationId;
    
    /**
     * Perform SOAP login to Salesforce
     * @return true if login successful, false otherwise
     */
    public boolean login() {
        try {
            String username = ConfigReader.getSalesforceUsername();
            String password = ConfigReader.getSalesforcePassword();
            
            // Determine if this is a sandbox or production org
            String loginUrl = isSandboxOrg(username) ? SALESFORCE_SANDBOX_LOGIN_URL : SALESFORCE_LOGIN_URL;
            
            String soapRequest = buildSoapRequest(username, password);
            String response = sendSoapRequest(loginUrl, soapRequest);
            
            if (parseLoginResponse(response)) {
                System.out.println("SOAP Login successful");
                System.out.println("Session ID: " + sessionId);
                System.out.println("Server URL: " + serverUrl);
                return true;
            } else {
                System.err.println("SOAP Login failed");
                return false;
            }
            
        } catch (Exception e) {
            System.err.println("Error during SOAP login: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Check if the username indicates a sandbox org
     */
    private boolean isSandboxOrg(String username) {
        return username.contains(".sandbox") || username.contains(".cs") || 
               username.contains(".scratch") || username.contains(".dev");
    }
    
    /**
     * Build SOAP request for login
     */
    private String buildSoapRequest(String username, String password) {
        return "<?xml version=\"1.0\" encoding=\"utf-8\"?>" +
                "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" " +
                "xmlns:urn=\"urn:partner.soap.sforce.com\">" +
                "<soapenv:Header>" +
                "<urn:CallOptions>" +
                "<urn:client>AutomationFramework</urn:client>" +
                "</urn:CallOptions>" +
                "</soapenv:Header>" +
                "<soapenv:Body>" +
                "<urn:login>" +
                "<urn:username>" + username + "</urn:username>" +
                "<urn:password>" + password + "</urn:password>" +
                "</urn:login>" +
                "</soapenv:Body>" +
                "</soapenv:Envelope>";
    }
    
    /**
     * Send SOAP request to Salesforce
     */
    private String sendSoapRequest(String url, String soapRequest) throws Exception {
        HttpClient httpClient = HttpClients.createDefault();
        HttpPost httpPost = new HttpPost(url);
        
        // Set headers
        httpPost.setHeader("Content-Type", "text/xml; charset=UTF-8");
        httpPost.setHeader("SOAPAction", "login");
        
        // Set request body
        StringEntity entity = new StringEntity(soapRequest, StandardCharsets.UTF_8);
        httpPost.setEntity(entity);
        
        // Execute request
        HttpResponse response = httpClient.execute(httpPost);
        HttpEntity responseEntity = response.getEntity();
        
        if (responseEntity != null) {
            return EntityUtils.toString(responseEntity);
        }
        
        return null;
    }
    
    /**
     * Parse login response and extract session information
     */
    private boolean parseLoginResponse(String response) {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(new ByteArrayInputStream(response.getBytes(StandardCharsets.UTF_8)));
            
            // Check for fault
            NodeList faultNodes = document.getElementsByTagName("soapenv:Fault");
            if (faultNodes.getLength() > 0) {
                Element faultElement = (Element) faultNodes.item(0);
                String faultString = getElementText(faultElement, "faultstring");
                System.err.println("SOAP Fault: " + faultString);
                return false;
            }
            
            // Extract session information
            NodeList resultNodes = document.getElementsByTagName("result");
            if (resultNodes.getLength() > 0) {
                Element resultElement = (Element) resultNodes.item(0);
                
                sessionId = getElementText(resultElement, "sessionId");
                serverUrl = getElementText(resultElement, "serverUrl");
                userId = getElementText(resultElement, "userId");
                organizationId = getElementText(resultElement, "organizationId");
                
                return sessionId != null && !sessionId.isEmpty();
            }
            
            return false;
            
        } catch (Exception e) {
            System.err.println("Error parsing SOAP response: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Get text content from an element
     */
    private String getElementText(Element parent, String tagName) {
        NodeList nodes = parent.getElementsByTagName(tagName);
        if (nodes.getLength() > 0) {
            return nodes.item(0).getTextContent();
        }
        return null;
    }
    
    /**
     * Get session ID
     */
    public String getSessionId() {
        return sessionId;
    }
    
    /**
     * Get server URL
     */
    public String getServerUrl() {
        return serverUrl;
    }
    
    /**
     * Get user ID
     */
    public String getUserId() {
        return userId;
    }
    
    /**
     * Get organization ID
     */
    public String getOrganizationId() {
        return organizationId;
    }
    
    /**
     * Check if login was successful
     */
    public boolean isLoggedIn() {
        return sessionId != null && !sessionId.isEmpty();
    }
    
    /**
     * Get the Salesforce org URL for navigation
     */
    public String getOrgUrl() {
        if (serverUrl != null && !serverUrl.isEmpty()) {
            // Extract the org URL from server URL
            // serverUrl format: https://orgname.my.salesforce.com/services/Soap/u/58.0
            // We need: https://orgname.my.salesforce.com
            if (serverUrl.contains("/services/")) {
                return serverUrl.substring(0, serverUrl.indexOf("/services/"));
            }
            return serverUrl;
        }
        return null;
    }
    
    /**
     * Get the session ID for API calls
     */
    public String getSessionIdForAPI() {
        return sessionId;
    }
}
