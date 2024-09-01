package com.java.versioncomparison.version08.splititerator;


public class Person {

    /**
     * @param first_name
     * @param last_name
     * @param country
     */
    public Person(String first_name, String last_name, String country) {
        super();
        First_name = first_name;
        Last_name = last_name;
        this.country = country;
    }

    private String First_name;
    private String Last_name;
    private String country;
    
    /**
     * @return the first_name
     */
    public String getFirst_name() {
        return First_name;
    }
    
    /**
     * @param first_name the first_name to set
     */
    public void setFirst_name(String first_name) {
        First_name = first_name;
    }
    
    /**
     * @return the last_name
     */
    public String getLast_name() {
        return Last_name;
    }
    
    /**
     * @param last_name the last_name to set
     */
    public void setLast_name(String last_name) {
        Last_name = last_name;
    }
    
    /**
     * @return the country
     */
    public String getCountry() {
        return country;
    }
    
    /**
     * @param country the country to set
     */
    public void setCountry(String country) {
        this.country = country;
    }

    
}
