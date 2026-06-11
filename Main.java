/**
 * Inputs ID Data From ID Card to Code.
 * @author Michael Forbes
 */
public class Main
{
	public static void main(String[] args)
	{
		//DECLARATION + INITIALIZATION SECTION
		String surname = "SPECIMEN";
		String Givenname = "Test-V";
		String USCIS = "000-000-725";
		String Category = "C09";
		String Card = "SRC0000000725";
		String Countryofbirth = "Ethiopia";
		String Termsandconditions = "None";
		String Dateofbirth = "01 JAN 1920";
		String Sex = "M";
		String Validfrom = "01/01/80";
		String Cardexpires = "05/10/11";



        //INPUT SECTION
		// N/A
		
		//CALCULATION SECTION
		
		//OUTPUT SECTION
		System.out.println("╔══════════════════════════════════════════════════════════════════════");
		System.out.println("║         UNITED STATES OF AMERICA");
		System.out.println("║                                  EMPLOYMENT AUTHORIZATION CARD");
		System.out.println("║                       Surname");
		System.out.println("║                       "+surname);
		System.out.println("║  .----.    .----.     Given Name");
		System.out.println("║ (   ^  \\  /  ^   )    "+Givenname);
		System.out.println("║        |  |           USCIS#         Category   Card#");
		System.out.println("║       _/  \\_          "+USCIS+"      "+Category+"      "+Card);
		System.out.println("║      (_    _)         Country of Birth");
		System.out.println("║   ,    `--`    ,      "+Countryofbirth);
		System.out.println("║   \\'-.______.-'/      Terms and Conditions");
		System.out.println("║    \\          /       "+Termsandconditions);
		System.out.println("║     '.--..--.'        Date of Birth   Sex");
		System.out.println("║       `\"\"\"\"\"`         "+Dateofbirth+"     "+Sex);
		System.out.println("║                       Valid From:     "+Validfrom);
		System.out.println("║                       Card Expires:   "+Cardexpires);
		System.out.println("║ ascii art by: jgs     NOT VALID FOR REENTRY TO U.S.");
		System.out.println("╚══════════════════════════════════════════════════════════════════════");
		//ascii art credit: http://www.oocities.org/spunk1111/bodypart.htm
	}
}