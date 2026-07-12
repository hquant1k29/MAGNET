public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int num = 0;
		
    Scanner sc = new Scanner (System.in);
		
    System.out.print ("Enter an integer number: ");
		
    num = sc.nextInt ();
		
    if (num <= 0) System.out.print ("Enter numbers greater than 0");
		
    else  {
		
        NumberToWorld a = new NumberToWorld ();
			
        System.out.print ("After conversion number in words is :");
			
        a.pw2 ((num / 1000000000), " Hundred");
			
        a.pw2 ((num / 10000000) % 100, " crore");
			
        a.pw2 (((num / 100000) % 100), " lakh");
			
        a.pw2 (((num / 1000) % 100), " thousand");
			
        a.pw2 (((num / 100) % 10), " hundred");
			
        a.pw2 ((num % 100), " ");
			
    
		}

	}


}