import java.util.Scanner;

public class PalindromeRunner
	{
		static String givenPalindrome;
		
		public static void main(String[] args)
			{
				askForPalindrome();
				checkPalindrome();
				returnPalindromeAnswer();

			}

		private static void askForPalindrome()
			{
				System.out.println("Give me a statement (this can include spaces) and I'll tell you if it's a palindrome");
				Scanner userStringInput = new Scanner(System.in);
				givenPalindrome = userStringInput.nextLine();
				
			}

		private static void checkPalindrome()
			{
				// TODO Auto-generated method stub
				
			}

		private static void returnPalindromeAnswer()
			{
				// TODO Auto-generated method stub
				
			}

	}
