package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import util.Util;

/**
 * Class Of Department
 * @author Noah Legon-Nolet
 */
@ToString
@EqualsAndHashCode
@Getter
public class Department {
    @Setter private String departmentName;
    private final String departmentId;

    private static int nextId = 1;

    public Department(String departmentName) {
        if (isDepartmentNameValid(departmentName)) {
            this.departmentName = Util.toTitleCase(departmentName);
            this.departmentId = String.format("D%02d", nextId++);
        } else {
            this.departmentName = null;
            this.departmentId = null;
        }
    }

    /**
     * Checks if the department name is valid if it contains only letters and spaces and no digits or special characters
     * @param departmentName the department name given
     * @return true or false depending on if there is only spaces and letters or not
     */
    private static boolean isDepartmentNameValid(String departmentName) {
        if (departmentName == null) {
            return false;
        }

        for (int i = 0; i < departmentName.length(); i++) {
            char c = departmentName.charAt(i);
            if (!Character.isLetter(c) && !Character.isSpaceChar(c)) {
                return false;
            }
        }

        return true;
    }
}
