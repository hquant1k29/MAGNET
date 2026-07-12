public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int x = 0;
		
    Scanner input = new Scanner (System.in);
		
    System.out.print ("Enter an integer amount: ");
		
    x = input.nextInt ();
		
    if (x <= 0) System.out.print ("Please enter numbers greater than 0");
		
    else  {
		
        ReverseNumberToWord r = new ReverseNumberToWord ();
			
        System.out.print ("After conversion number in reverse words is :");
			
        r.pw ((x / 1000000000), " Hundred");
			
        r.pw ((x / 10000000) % 100, " Crore");
			
        r.pw (((x / 100000) % 100), " Lakh");
			
        r.pw (((x / 1000) % 100), " Thousand");
			
        r.pw (((x / 100) % 10), " Hundred");
			
        r.pw ((x % 100), " ");
			
    
		}

	}


}