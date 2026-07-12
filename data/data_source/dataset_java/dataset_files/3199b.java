public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int n = 0;
		
    Scanner s = new Scanner (System.in);
		
    System.out.print ("Enter an integer number: ");
		
    n = s.nextInt ();
		
    if (n <= 0) System.out.print ("Enter numbers greater than 0");
		
    else  {
		
        NumberToWord b = new NumberToWord ();
			
        System.out.print ("After conversion number in words is :");
			
        b.pw ((n / 100000000), " Hundred");
			
        b.pw ((n / 1000000) % 100, " core");
			
        b.pw (((n / 10000) % 100), " lac");
			
        b.pw (((n / 100) % 100), " thousand");
			
        b.pw (((n / 10) % 10), " hundred");
			
        b.pw ((n % 10), " ");
			
    
		}

	}


}