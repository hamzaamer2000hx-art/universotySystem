package com.digi.studentManagement.utils;

public class ValidationUtils {

    /**
     * generate university email for the students based on the username and enrollment year
     * @param firstName the first name of the student
     * @param lastName the last name of the student
     * @param enrollmentYear the year the user enrolled
     * @return a string representing the email for the student based on the first letter of the firstname .toLowerCase
     * and the last name + enrollment year
     */
    public static String generateEmail(String firstName,  String lastName, int enrollmentYear) {
        return String.format("%s%s%d@uni.com",
                firstName.substring(0,1).toLowerCase(),
                lastName.toLowerCase(),
                enrollmentYear
        );
    }

}
