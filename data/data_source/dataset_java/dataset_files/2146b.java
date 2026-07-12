public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int nr = 0;
		
    Scanner scans2 = new Scanner (System.in);
		
    System.out.print ("Please enter an integer amount: ");
		
    nr = scans2.nextInt ();
		
    if (nr <= 0) System.out.print ("Please enter numbers greater than 0");
		
    else  {
		
        ConvertToNumberWord cvtw = new ConvertToNumberWord ();
			
        System.out.print ("After conversion number in words is :");
			
        cvtw.pw ((nr / 1000000000), " Hundred");
			
        cvtw.pw ((nr / 10000000) % 100, " Crore");
			
        cvtw.pw (((nr / 100000) % 100), " Hundred thousand");
			
        cvtw.pw (((nr / 1000) % 100), " Thousand");
			
        cvtw.pw (((nr / 100) % 10), " Hundred");
			
        cvtw.pw ((nr % 100), " ");
			
    
		}

	}


}