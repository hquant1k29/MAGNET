public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int n = 0;
		
    Scanner s = new Scanner (System.in);
		
    System.out.print ("Enter an integer number: ");
		
    n = s.nextInt ();
		
    if (n <= 0) System.out.print ("Enter numbers greater than 0");
		
    else  {
		
        NumberToWord c = new NumberToWord ();
			
        System.out.print ("After conversion number in words is :");
			
        c.pw ((n / 100000000), " Hundred");
			
        c.pw ((n / 10000000) % 10, " Million");
			
        c.pw (((n / 1000000) % 10), " core");
			
        c.pw (((n / 10000) % 100), " lac");
			
        c.pw (((n / 100) % 100), " thousand");
			
        c.pw ((n % 100), " ");
			
    
		}

	}


}