package org.example;

public class Address {
    private int streetNo;
    private String street;
    private String city;
    private Province province;
    private String postalCode;

    public enum Province {
        QC, NL, NS, NB, PEI, ON, MB, SK, AB, BC, // Provinces
        NU, YK, NWT // Territories
    }
}
