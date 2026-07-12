public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int nro = 0;
		
    Scanner scn2 = new Scanner (System.in);
		
    System.out.print ("Please enter an integer amount: ");
		
    nro = scn2.nextInt ();
		
    if (nro <= 0) System.out.print ("Please enter numbers greater than 0");
		
    else  {
		
        WordsToNumber wtn = new WordsToNumber ();
			
        System.out.print ("After conversion number in words is :");
			
        wtn.pw ((nro / 1000000000), " Hundred");
			
        wtn.pw ((nro / 10000000) % 100, " Crore");
			
        wtn.pw (((nro / 100000) % 100), " Lakh");
			
        wtn.pw (((nro / 1000) % 100), " Thousand");
			
        wtn.pw (((nro / 100) % 10), " Hundred");
			
        wtn.pw ((nro % 100), " ");
			
    
		}

	}


}