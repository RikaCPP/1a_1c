package aufgabe1b;
import java.util.Scanner;

public class Aufgabe1b {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner myscanner = new Scanner(System.in);
		
		int lenght = 0;
		int height = 0;
		
		System.out.println("Lenght?:");
		boolean valid_input_exists;
		do{
			valid_input_exists = true;
			try {
				lenght = myscanner.nextInt();
			}
			catch(Exception e)
			{
				System.out.println("Unvalid input. Try again");
				valid_input_exists = false;
				myscanner.next();
			}
		} while(!valid_input_exists);
		
		System.out.println("Height?:");
		do{
			valid_input_exists = true;
			try {
				height = myscanner.nextInt();
			}
			catch(Exception e)
			{
				System.out.println("Unvalid input. Try again");
				valid_input_exists = false;
				myscanner.next();
			}
		} while(!valid_input_exists);
		
		char character = 'a';
		System.out.println("Character?:");
		do{
			try {
				character = myscanner.next().charAt(0);
			}
			catch(Exception e)
			{
				System.out.println("Unvalid input. Try again");
				myscanner.next();
			}
		} while(!Character.isAlphabetic(character));
		
		System.out.println("lenght : " + lenght);
		System.out.println("character : " + character);
		for(int hcount = 0; hcount < height;hcount++)
		{
			for(int lcount = 0; lcount < lenght;lcount++)
			{
				System.out.print(character);
			}
			System.out.print("\n");
		}
	}

}
