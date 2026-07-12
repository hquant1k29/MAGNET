public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int n = 0;
		
    Scanner s = new Scanner (System.in);
		
    System.out.print ("Please enter an integer number: ");
		
    n = s.nextInt ();
		
    if (n <= 0) System.out.print ("Please enter numbers greater than 0");
		
    else  {
		
        NumberToWord b = new NumberToWord ();
			
        System.out.print ("After conversion number in words is :");
			
        b.pw ((n / 1000000000), " Hundred");
			
        b.pw ((n / 10000000) % 100, " crore");
			
        b.pw (((n / 100000) % 100), " hundred thousand");
			
        b.pw (((n / 1000) % 100), " thousand");
			
        b.pw (((n / 100) % 10), " hundred");
			
        b.pw ((n % 100), " ");
			
    
		}

	}


}