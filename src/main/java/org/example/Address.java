package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * Class of Address
 * @author Noah Legon-Nolet
 */
@Getter
@ToString
@EqualsAndHashCode
public class Address {
    @Setter private int streetNo;
    @Setter private String street;
    @Setter private String city;
    @Setter private Province province;
    private String postalCode;

    public enum Province {
        QC, NL, NS, NB, PEI, ON, MB, SK, AB, BC, // Provinces
        NU, YK, NWT // Territories
    }

    public Address(int streetNo, String street, String city, Province province, String postalCode) {
        if (isPostalCodeValid(postalCode)) {
            this.streetNo = streetNo;
            this.street = street;
            this.city = city;
            this.province = province;
            this.postalCode = postalCode.toUpperCase();
        } else {
            this.streetNo = -1;
            this.street = null;
            this.city = null;
            this.province = null;
            this.postalCode = null;
        }
    }

    /**
     * Checks if the postal code is valid by checking if it follows a code like this "A1B2C3"
     * @param postalCode postal code provided
     * @return true or false depending on if the postal code is valid or not
     */
    private static boolean isPostalCodeValid (String postalCode) {
        if (postalCode == null || postalCode.length() != 6) {
            return false;
        }

        for (int i = 0; i < postalCode.length(); i++) {
            char c = postalCode.charAt(i);
            if (i % 2 == 0 ? !Character.isLetter(c) : !Character.isDigit(c)) {
                return false;
            }
        }

        return true;
    }

    public void setPostalCode(String postalCode) {
       if (isPostalCodeValid(postalCode)) {
           this.postalCode = postalCode.toUpperCase();
       }
    }
}
