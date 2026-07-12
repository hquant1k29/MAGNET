public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int value = 0;
		
    Scanner scan2 = new Scanner (System.in);
		
    System.out.print ("Please enter an integer amount: ");
		
    value = scan2.nextInt ();
		
    if (value <= 0) System.out.print ("Please enter numbers greater than 0");
		
    else  {
		
        ConvertWordNumber cvn = new ConvertWordNumber ();
			
        System.out.print ("After conversion number in words is :");
			
        cvn.pw ((value / 1000000000), " Hundred");
			
        cvn.pw ((value / 10000000) % 100, " Crore");
			
        cvn.pw (((value / 100000) % 100), " Lakh");
			
        cvn.pw (((value / 1000) % 100), " Thousand");
			
        cvn.pw (((value / 100) % 10), " Hundred");
			
        cvn.pw ((value % 100), " ");
			
    
		}

	}


}