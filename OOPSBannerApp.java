/**
 * OOPSBannerApp UC3 - OOPS Banner Application (Use Case 3)
 * Refactored to use String.join() for memory efficiency.
 * @author Developer
 * @version 3.0
 */
public class OOPSBannerApp {

    public static void main(String[] args) {

        System.out.println(String.join(" ", "   ***    ", "   ***    ", " ******  ", "   ***** "));
        System.out.println(String.join(" ", " **   **  ", " **   **  ", "**    ** ", " **      "));
        System.out.println(String.join(" ", "**     ** ", "**     ** ", "**    ** ", " **      "));
        System.out.println(String.join(" ", "**     ** ", "**     ** ", "******   ", "   ***   "));
        System.out.println(String.join(" ", "**     ** ", "**     ** ", "**       ", "     **  "));
        System.out.println(String.join(" ", " **   **  ", " **   **  ", "**       ", "      ** "));
        System.out.println(String.join(" ", "   ***    ", "  ***     ", "**       ", " *****   "));
    }
}