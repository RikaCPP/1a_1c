package aufgabe1c;
import java.util.Scanner;

public class CustomUtil {
	public int scanForInt(Scanner scanner)
	{
		int retValue = 0;
		boolean valid_input_exists = true;
		do{
			valid_input_exists = true;
			try {
				retValue = scanner.nextInt();
			}
			catch(Exception e)
			{
				System.out.println("Unvalid input. Try again");
				valid_input_exists = false;
				scanner.next();
			}
		} while(!valid_input_exists);
		return retValue;
	}
	
	public int scanForInt(Scanner scanner, int min, int max)
	{
		int retValue = 0;
		boolean valid_input_exists = true;
		do{
			valid_input_exists = true;
			try {
				retValue = scanner.nextInt();
			}
			catch(Exception e)
			{
				System.out.println("Unvalid input. Try again");
				valid_input_exists = false;
				scanner.next();
			}
			if(valid_input_exists)
			{
				if(retValue>max||retValue<min)
				{
					System.out.println("Range exceeded");
				}
			}
		} while((!valid_input_exists)||retValue>max||retValue<min);
		return retValue;
	}
	
	public char scanForFirstChar(Scanner scanner)
	{
		char retValue = ' ';
		do{
			try {
				retValue = scanner.next().charAt(0);
			}
			catch(Exception e)
			{
				System.out.println("Unvalid input. Try again");
				scanner.next();
			}
		} while(!Character.isAlphabetic(retValue));
		return retValue;
	}
}
