public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int nu = 0;
		
    Scanner scanner1 = new Scanner (System.in);
		
    System.out.print ("Please enter an integer amount: ");
		
    nu = scanner1.nextInt ();
		
    if (nu <= 0) System.out.print ("Please enter numbers greater than 0");
		
    else  {
		
        ConvertNumberWord cwr = new ConvertNumberWord ();
			
        System.out.print ("After conversion number in words is :");
			
        cwr.pw ((nu / 1000000000), " Hundred");
			
        cwr.pw ((nu / 10000000) % 100, " Crore");
			
        cwr.pw (((nu / 100000) % 100), " Hundred thousand");
			
        cwr.pw (((nu / 1000) % 100), " Thousand");
			
        cwr.pw (((nu / 100) % 10), " Hundred");
			
        cwr.pw ((nu % 100), " ");
			
    
		}

	}


}