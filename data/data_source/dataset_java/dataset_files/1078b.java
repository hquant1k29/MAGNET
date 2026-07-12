public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int num = 0;
		
    Scanner scan = new Scanner (System.in);
		
    System.out.print ("Please enter a number: ");
		
    num = scan.nextInt ();
		
    if (num <= 0) System.out.print ("Please enter a number greater than 0");
		
    else  {
		
        WordToNumber wtn = new WordToNumber ();
			
        System.out.print ("After conversion number in words is :");
			
        wtn.pw ((num / 1000000000), " Hundred");
			
        wtn.pw ((num / 10000000) % 100, " Crore");
			
        wtn.pw (((num / 100000) % 100), " Lakh");
			
        wtn.pw (((num / 1000) % 100), " Thousand");
			
        wtn.pw (((num / 100) % 10), " Hundred");
			
        wtn.pw ((num % 100), " ");
			
    
		}

	}


}