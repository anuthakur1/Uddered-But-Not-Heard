/*
ID: anuthakur
LANG: JAVA
TASK: Uddered But Not Herd
*/
//package test;
import java.util.Scanner;

public class UdderedButNotHerd {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		String alphabet = in.nextLine();
		String lettersHeard = "12";
		
		if (in.hasNextLine()) {
	        lettersHeard = in.nextLine();
	    }
				
		int totalRounds = 0, lastIndex = 0;
		for (int i = 0; i < lettersHeard.length(); i++) {
			if (i == 0) {
				totalRounds++;
				lastIndex = alphabet.indexOf(lettersHeard.charAt(i));
			}
			else {
				if (alphabet.indexOf(lettersHeard.charAt(i)) > lastIndex) {
					lastIndex = alphabet.indexOf(lettersHeard.charAt(i));
				}
				else {
					totalRounds++;
					lastIndex = alphabet.indexOf(lettersHeard.charAt(i));
				}
			}
		}
		
		System.out.println(totalRounds);

	}

}
