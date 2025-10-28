package com.automation.model;

public class Account {
    
    private String accountName;
    private String accountNumber;
    private String phone;
    private String website;
    private String industry;
    private String type;
    private String billingStreet;
    private String billingCity;
    private String billingState;
    private String billingPostalCode;
    private String billingCountry;
    private String description;
    private String parentAccount;
    private String accountSource;
    private String rating;
    private String ownership;
    private String sla;
    private String upsellOpportunity;
    private String customerPriority;
    private String active;
    private String numberOfEmployees;
    private String sicCode;
    private String tickerSymbol;
    private String dunsNumber;
    private String tradestyle;
    private String naicsCode;
    private String naicsDescription;
    private String yearStarted;
    private String sicDescription;
    
    // Default constructor
    public Account() {
    }
    
    // Constructor with required fields
    public Account(String accountName) {
        this.accountName = accountName;
    }
    
    // Constructor with common fields
    public Account(String accountName, String phone, String website, String industry) {
        this.accountName = accountName;
        this.phone = phone;
        this.website = website;
        this.industry = industry;
    }
    
    // Getters and Setters
    public String getAccountName() {
        return accountName;
    }
    
    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }
    
    public String getAccountNumber() {
        return accountNumber;
    }
    
    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }
    
    public String getPhone() {
        return phone;
    }
    
    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    public String getWebsite() {
        return website;
    }
    
    public void setWebsite(String website) {
        this.website = website;
    }
    
    public String getIndustry() {
        return industry;
    }
    
    public void setIndustry(String industry) {
        this.industry = industry;
    }
    
    public String getType() {
        return type;
    }
    
    public void setType(String type) {
        this.type = type;
    }
    
    public String getBillingStreet() {
        return billingStreet;
    }
    
    public void setBillingStreet(String billingStreet) {
        this.billingStreet = billingStreet;
    }
    
    public String getBillingCity() {
        return billingCity;
    }
    
    public void setBillingCity(String billingCity) {
        this.billingCity = billingCity;
    }
    
    public String getBillingState() {
        return billingState;
    }
    
    public void setBillingState(String billingState) {
        this.billingState = billingState;
    }
    
    public String getBillingPostalCode() {
        return billingPostalCode;
    }
    
    public void setBillingPostalCode(String billingPostalCode) {
        this.billingPostalCode = billingPostalCode;
    }
    
    public String getBillingCountry() {
        return billingCountry;
    }
    
    public void setBillingCountry(String billingCountry) {
        this.billingCountry = billingCountry;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getParentAccount() {
        return parentAccount;
    }
    
    public void setParentAccount(String parentAccount) {
        this.parentAccount = parentAccount;
    }
    
    public String getAccountSource() {
        return accountSource;
    }
    
    public void setAccountSource(String accountSource) {
        this.accountSource = accountSource;
    }
    
    public String getRating() {
        return rating;
    }
    
    public void setRating(String rating) {
        this.rating = rating;
    }
    
    public String getOwnership() {
        return ownership;
    }
    
    public void setOwnership(String ownership) {
        this.ownership = ownership;
    }
    
    public String getSla() {
        return sla;
    }
    
    public void setSla(String sla) {
        this.sla = sla;
    }
    
    public String getUpsellOpportunity() {
        return upsellOpportunity;
    }
    
    public void setUpsellOpportunity(String upsellOpportunity) {
        this.upsellOpportunity = upsellOpportunity;
    }
    
    public String getCustomerPriority() {
        return customerPriority;
    }
    
    public void setCustomerPriority(String customerPriority) {
        this.customerPriority = customerPriority;
    }
    
    public String getActive() {
        return active;
    }
    
    public void setActive(String active) {
        this.active = active;
    }
    
    public String getNumberOfEmployees() {
        return numberOfEmployees;
    }
    
    public void setNumberOfEmployees(String numberOfEmployees) {
        this.numberOfEmployees = numberOfEmployees;
    }
    
    public String getSicCode() {
        return sicCode;
    }
    
    public void setSicCode(String sicCode) {
        this.sicCode = sicCode;
    }
    
    public String getTickerSymbol() {
        return tickerSymbol;
    }
    
    public void setTickerSymbol(String tickerSymbol) {
        this.tickerSymbol = tickerSymbol;
    }
    
    public String getDunsNumber() {
        return dunsNumber;
    }
    
    public void setDunsNumber(String dunsNumber) {
        this.dunsNumber = dunsNumber;
    }
    
    public String getTradestyle() {
        return tradestyle;
    }
    
    public void setTradestyle(String tradestyle) {
        this.tradestyle = tradestyle;
    }
    
    public String getNaicsCode() {
        return naicsCode;
    }
    
    public void setNaicsCode(String naicsCode) {
        this.naicsCode = naicsCode;
    }
    
    public String getNaicsDescription() {
        return naicsDescription;
    }
    
    public void setNaicsDescription(String naicsDescription) {
        this.naicsDescription = naicsDescription;
    }
    
    public String getYearStarted() {
        return yearStarted;
    }
    
    public void setYearStarted(String yearStarted) {
        this.yearStarted = yearStarted;
    }
    
    public String getSicDescription() {
        return sicDescription;
    }
    
    public void setSicDescription(String sicDescription) {
        this.sicDescription = sicDescription;
    }
    
    @Override
    public String toString() {
        return "Account{" +
                "accountName='" + accountName + '\'' +
                ", accountNumber='" + accountNumber + '\'' +
                ", phone='" + phone + '\'' +
                ", website='" + website + '\'' +
                ", industry='" + industry + '\'' +
                ", type='" + type + '\'' +
                ", billingStreet='" + billingStreet + '\'' +
                ", billingCity='" + billingCity + '\'' +
                ", billingState='" + billingState + '\'' +
                ", billingPostalCode='" + billingPostalCode + '\'' +
                ", billingCountry='" + billingCountry + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        Account account = (Account) obj;
        
        if (accountName != null ? !accountName.equals(account.accountName) : account.accountName != null)
            return false;
        if (accountNumber != null ? !accountNumber.equals(account.accountNumber) : account.accountNumber != null)
            return false;
        if (phone != null ? !phone.equals(account.phone) : account.phone != null)
            return false;
        if (website != null ? !website.equals(account.website) : account.website != null)
            return false;
        if (industry != null ? !industry.equals(account.industry) : account.industry != null)
            return false;
        if (type != null ? !type.equals(account.type) : account.type != null)
            return false;
        
        return true;
    }
    
    @Override
    public int hashCode() {
        int result = accountName != null ? accountName.hashCode() : 0;
        result = 31 * result + (accountNumber != null ? accountNumber.hashCode() : 0);
        result = 31 * result + (phone != null ? phone.hashCode() : 0);
        result = 31 * result + (website != null ? website.hashCode() : 0);
        result = 31 * result + (industry != null ? industry.hashCode() : 0);
        result = 31 * result + (type != null ? type.hashCode() : 0);
        return result;
    }
}
