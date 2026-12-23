import java.util.Scanner;

public class U3A6SimpleInvestments {

	public static void main(String[] args) {
		Scanner scan = new Scanner (System.in);
		
		// All values
		
		String invest1 = "";
		String invest2 = "";
		String input;
		double amt1 = 0;
		double amt2 = 0;
		int term1 = 0;
		int term2 = 0;
		double total = 0;
		double interest1 = 0;
		double interest2 = 0;
		double termInterest1 = 0;
		double termInterest2 = 0;
		double interestRate1 = 0;
		double interestRate2 = 0;
		
		welcome();
		
		//First User input
		
		System.out.println("Your investments");
		System.out.print(" First Investment type? ");
		invest1 = scan.nextLine();
		System.out.print(" Amount Investing? $");
		input = scan.nextLine();
		amt1 = Double.parseDouble(input);
		System.out.println(" How many years are you investing for? ");
		input = scan.nextLine();
		term1 = Integer.parseInt(input);
		System.out.println("-----------------------------------------------------");
		
		//Second User input
		
		System.out.print(" Second Investment type? ");
		invest2 = scan.nextLine();
		System.out.print(" Amount Invested? $");
		input = scan.nextLine();
		amt2 = Double.parseDouble(input);
		System.out.print(" How many years are you investing for? ");
		input = scan.nextLine();
		term2 = Integer.parseInt(input);
		scan.close();
		System.out.println("\n");
		System.out.println("Your Investment Portfolio: ");
		System.out.println("\n");
		
		// Interest rates
		
		
		//Final total with interest
		
		if(amt1<=1000)
		{
			interest1 = 0.05;
		}
		else if(amt1>1000 && amt1<=5000)
		{
			interest1 = 0.1;
		}
		if(amt2<=1000)
		{
			interest2 = 0.05;
		}
		else if(amt2>1000 && amt2<=5000)
		{
			interest2 = 0.1;
		}
		if(amt1>=10000||amt2>=10000)
		{
			interest1 = 0.2;
			interest2 = 0.2;
		}
		
		if(term1>5)
		{
			termInterest1 = 0.02;
		}
		else if(term2>5)
		{
			termInterest2 = 0.02;
		}
		
		interestRate1 = interest1*100;
		interestRate2 = interest2 * 100;
		
		double interestMoney = amt1 * interest1;
		double interestMoney2 = amt2 * interest2;
		
		total = amt1 + interestMoney + (amt1*termInterest1);
		double otherTotal = amt2 + interestMoney2 + (amt2*termInterest2);
		
		double finalTotal = total + otherTotal;
		
		//Formatted printing (String (investment), int(term), double(amount), double(interest%), double(interest earned), double(total))
		
		System.out.printf("%-16s%-13s %-6s %-3s %-10s %-10s\n", "Investments ", "Terms (Years) ", "Amount ($)", "Interest Rate (%)", "Interest Earned", " Total ($) ");
		System.out.printf("%-60s\n", "=======================================================================================");
		System.out.printf("%-16s  %-13d $%-12.2f %-13.0f     $%-14.2f $%-11.2f\n", invest1, term1, amt1, interestRate1, interestMoney, total);
		System.out.printf("%-16s  %-13d $%-12.2f %-13.0f     $%-14.2f $%-11.2f\n", invest2, term2, amt2, interestRate2, interestMoney, otherTotal);
		System.out.println("\n");
		System.out.printf("%-79s $%-1.2f\n","Final Amount: ",finalTotal);


	}
	private static void welcome() {
		System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⣀⣀⣀⡀⠀⠀⠀⠀\r\n"
				+ "⠀⠀⠀⠀⠀⠀⣀⡾⠧⠀⠀⠥⢀⡀⠀⠀\r\n"
				+ "⠀⠀⠀⢀⣴⠋⠁⠀⠀⠀⠀⠀⠀⠀⠑⡄\r\n"
				+ "⠀⠀⢠⡟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⠁\r\n"
				+ "⠀⢀⣻⠁⠀⠀⠀⣰⢿⠀⠸⣽⣗⠖⠃⠀\r\n"
				+ "⠀⠸⢼⠀⠀⠀⠀⣗⢽⠀⠄⠀⠁⠀⠀⠀\r\n"
				+ "⠀⢸⠝⡆⠀⠀⠀⠈⠛⠃⠰⠤⢀⠀⠀⠀\r\n"
				+ "⠀⠀⢯⠜⠦⡀⠀⠀⠀⠀⠀⠀⠀⠉⢂⠀\r\n"
				+ "⠀⠀⠀⠓⢎⣝⠕⣲⡆⠀⡀⠀⠀⠀⠀⠆\r\n"
				+ "⠀⠀⠀⠀⣄⠈⢙⢕⡇⠀⣿⡆⠀⠀⠀⢸\r\n"
				+ "⠀⣠⠔⠉⠈⠑⠴⢬⡇⠀⡷⠃⠀⠀⠀⡈\r\n"
				+ "⠸⡡⢓⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣰⠁\r\n"
				+ "⠀⠈⠫⣎⡝⡢⢤⣀⠀⠀⣀⣀⡤⡾⠃⠀\r\n"
				+ "⠀⠀⠀⠀⠉⠚⣔⣿⣤⣤⡽⠓⠉⠀⠀⠀\r\n"
				+ "⠀⠀⠀⠀⠀⠀⠘⠛⠛⠋⠀⠀⠀⠀⠀⠀");
		System.out.println("\tWelcome to Noel Investments");
		System.out.println("\tWhere wealth is at the tip of your finger! ");
		System.out.println("\n");

	}


}
