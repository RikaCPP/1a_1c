package aufgabe1c;
import java.util.Scanner;
import aufgabe1c.CustomUtil;

public class Aufgabe1c {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner myscanner = new Scanner(System.in);
		CustomUtil customUtil = new CustomUtil();
		int lenght = 0;
		int height = 0;
		int x = 0;
		int y = 0;
		char character1 = 'a';
		char character2 = 'a';
		
		System.out.print("Lenght (1-10) : ");
		lenght = customUtil.scanForInt(myscanner,1,10);
		
		System.out.print("\nHeight (1-10) : ");
		height = customUtil.scanForInt(myscanner,1,10);
		
		System.out.print("\nX (1-" + lenght + ") : ");
		x = customUtil.scanForInt(myscanner,1,lenght) - 1;

		System.out.print("\nY (1-" + height + ") : ");
		y = customUtil.scanForInt(myscanner,1,height) - 1;
		
		System.out.println("\nCharacter1?:");
		character1 = customUtil.scanForFirstChar(myscanner);
		
		System.out.println("\nCharacter2?:");
		character2 = customUtil.scanForFirstChar(myscanner);
		
		for(int hcount = 0; hcount < height;hcount++)
		{
			for(int lcount = 0; lcount < lenght;lcount++)
			{
				if(hcount == x && lcount == y)
				{
					System.out.print(character2);
				}
				else
				{
					System.out.print(character1);
				}
			}
			System.out.print("\n");
		}
		
		myscanner.close();
	}

}
