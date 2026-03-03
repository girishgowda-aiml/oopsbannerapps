/**
 * OOPSBannerApp
 *
 * UC3 - Render OOPS as Banner using String.join()
 * Refactored version of UC2 for better memory efficiency
 *
 * @author Girish Gowda
 * @version 3.0
 */
public class OOPSBannerApp {

    /**
     * Main method - Entry point of Java application
     */
    public static void main(String[] args) {

        // Line 1
        System.out.println(String.join(" ",
                " *****  ",
                " *****  ",
                " ****** ",
                " ****** "));

        // Line 2
        System.out.println(String.join(" ",
                "*     * ",
                "*     * ",
                "*     * ",
                "*       "));

        // Line 3
        System.out.println(String.join(" ",
                "*     * ",
                "*     * ",
                "*     * ",
                "*       "));

        // Line 4
        System.out.println(String.join(" ",
                "*     * ",
                "*     * ",
                "******  ",
                " *****  "));

        // Line 5
        System.out.println(String.join(" ",
                "*     * ",
                "*     * ",
                "*       ",
                "     *  "));

        // Line 6
        System.out.println(String.join(" ",
                "*     * ",
                "*     * ",
                "*       ",
                "     *  "));

        // Line 7
        System.out.println(String.join(" ",
                " *****  ",
                " *****  ",
                "*       ",
                " ****** "));
    }
}