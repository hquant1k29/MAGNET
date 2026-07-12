public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int n = 0;
		
    Scanner s = new Scanner (System.in);
		
    System.out.print ("Enter an integer number: ");
		
    n = s.nextInt ();
		
    if (n <= 0) 
        System.out.print ("Enter numbers greater than 0");
		
    else  {
		
        NumberToWord a = new NumberToWord ();
			
        System.out.print ("After conversion number in words is :");
			
        int billion = n / 1000000000;
			
        a.pw (billion, " Hundred");
			
        int crore = (n / 10000000) % 100;
			
        a.pw (crore, " crore");
			
        int lakh = ((n / 100000) % 100);
			
        a.pw (lakh, " lakh");
			
        int thousand = ((n / 1000) % 100);
			
        a.pw (thousand, " thousand");
			
        int hundred = ((n / 100) % 10);
			
        a.pw (hundred, " hundred");
			
        int remainder = (n % 100);
			
        a.pw (remainder, " ");
			
    
		}

	}


}