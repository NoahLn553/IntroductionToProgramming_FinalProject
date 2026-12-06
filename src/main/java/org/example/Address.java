package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@EqualsAndHashCode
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
}
