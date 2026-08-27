package SourcePackages;

import java.util.regex.Pattern;

public class REGEX {

    // PHONE NUMBER REGEX
    private static final String PHONE_REGEX
            = "^[6-9]\\d{9}$";

    // CUSTOMER EMAIL REGEX
    private static final String EMAIL_REGEX
            = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";

    // PASSWORD REGEX
    private static final String PASSWORD_REGEX
            = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=*/-]).{4,}$";

    // EMPLOYEE ID REGEX
    private static final String EMP_ID_REGEX
            = "^EMP\\d{4}$";

    // CUSTOMER ID REGEX
    private static final String CUS_ID_REGEX
            = "^CUS\\d{4}$";

    // FOOD ID REGEX
    private static final String FOOD_ID_REGEX
            = "^FOOD\\d{4}$";

    // NAME REGEX
    private static final String NAME_REGEX
            = "^[a-zA-Z ]{2,}$";

    // NUMBER ONLY REGEX
    private static final String NUMBER_REGEX
            = "^[0-9]+$";

    // PHONE VALIDATION
    public static boolean isValidPhone(String phone) {
        return Pattern.matches(PHONE_REGEX, phone);
    }

    // EMAIL VALIDATION
    public static boolean isValidEmail(String email) {
        return Pattern.matches(EMAIL_REGEX, email);
    }

    // PASSWORD VALIDATION
    public static boolean isValidPassword(String password) {
        return Pattern.matches(PASSWORD_REGEX, password);
    }

    // EMPLOYEE ID VALIDATION
    public static boolean isValidEmpId(String empId) {
        return Pattern.matches(EMP_ID_REGEX, empId);
    }

    // CUSTOMER ID VALIDATION
    public static boolean isValidCusId(String cusId) {
        return Pattern.matches(CUS_ID_REGEX, cusId);
    }

    // FOOD ID VALIDATION
    public static boolean isValidFoodId(String foodId) {
        return Pattern.matches(FOOD_ID_REGEX, foodId);
    }

    // NAME VALIDATION
    public static boolean isValidName(String name) {
        return Pattern.matches(NAME_REGEX, name);
    }

    // NUMBER VALIDATION
    public static boolean isValidNumber(String number) {
        return Pattern.matches(NUMBER_REGEX, number);
    }

    // MAIN METHOD
    public static void main(String[] args) {

        // PHONE
        System.out.println(isValidPhone("9876543210"));

        // EMAIL
        System.out.println(isValidEmail("test@gmail.com"));

        // PASSWORD
        System.out.println(isValidPassword("Abc@123"));

        // EMPLOYEE ID
        System.out.println(isValidEmpId("e101"));

        // CUSTOMER ID
        System.out.println(isValidCusId("c201"));

        // FOOD ID
        System.out.println(isValidFoodId("f301"));

        // NAME
        System.out.println(isValidName("Aravind"));

        // NUMBER
        System.out.println(isValidNumber("12345"));
    }

    public static boolean EMPLOYEEID_REGEX(String empid) {
    throw new UnsupportedOperationException("Not supported yet.");
}
}
