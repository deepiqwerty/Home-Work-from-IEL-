package if_for_switch_for_Deepi;

import java.util.Scanner;

public class ExcerciseDeepi {
	
	public static void main(String[] args) {
		
		//Esercizio1
		/*Italian 
		 * Un negozio offre uno sconto speciale ai clienti che soddisfano almeno una di due condizioni: Sono membri del club fedeltà.
		 *Hanno speso più di 100 euro nell'ultimo acquisto.
		 * 
		 *English
		 * A shop offers a special discount to customers who meet at least one of the following two conditions:
		 * They are members of the loyalty club.
		 * They have spent more than €100 on their last purchase.
		 */
		
		//Solution
		
		boolean isMember  = false;
		int lastPurchase = 150;
		
		if (isMember || lastPurchase > 100 ) {
			System.out.println("You can have the special discount");
		}else {
			System.out.println("You cannot have the special discount");
		}
		
		//Esercizio2
		/*Italian 
		 * Scrivi un programma che chiede all'utente di inserire un numero compreso tra 10 e 20. 
		 * Usa l'operatore ||
		 * 
		 *English
		 * Write a program that asks the user to enter a number between 10 and 20.
		 * Use the || (OR) operator.
		 */
		
		//Solution
		
		Scanner toChoose = new Scanner(System.in);
		System.out.println("Enter a number between 10 and 20");
		
		int chosenNumber = toChoose.nextInt();
		
		if (chosenNumber < 10 || chosenNumber > 20) {
			System.out.println("Invalid! The number is not between 10 and 20.");
		}else {
			System.out.println("Valid! You entered: " + chosenNumber);
		}
		
		toChoose.close();
	}
	

}
