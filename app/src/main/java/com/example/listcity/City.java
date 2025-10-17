package com.example.listcity;

/**
 * This is a class that defines a city object
 */
public class City {
    private String city;        // Contains the city name
    private String province;    // Contains the province name

    /**
     * Initializes the class
     * @param city
     *      name of the city
     * @param province
     *      name of the province
     */
    City(String city, String province){
        this.city = city;
        this.province = province;
    }

    /**
     * Getter for the city name
     * @return
     *      Returns name of the city
     */
    String getCityName(){
        return this.city;
    }

    /**
     * Getter for the province name
     * @return
     *      Returns name of the province
     */
    String getProvinceName(){
        return this.province;
    }

    public int compareTo(Object o) {
        City city = (City) o;
        return this.city.compareTo(city.getCityName()); // this.city refers to the city name
    }
}

