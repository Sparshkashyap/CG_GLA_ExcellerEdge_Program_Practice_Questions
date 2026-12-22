/*
Q10. Combined Access Rights Checker
Filename: AccessRightsChecker.java
Question
Create a Java program to check three permissions using numeric flags.
- View = 1
- Edit = 2
- Delete = 4
Check each permission independently using the Bitwise AND (&) operator.

*/


import java.util.Scanner;

public class AccessRightsChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Permission Code: ");
        int code = sc.nextInt();

        String view = (code & 1) != 0 ? "Yes" : "No";
        String edit = (code & 2) != 0 ? "Yes" : "No";
        String delete = (code & 4) != 0 ? "Yes" : "No";

        System.out.println("Code " + code +
                " -> View: " + view +
                " | Edit: " + edit +
                " | Delete: " + delete);

        sc.close();
    }
}

