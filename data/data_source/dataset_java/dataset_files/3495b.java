public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Random ran = new Random ();
		
    int min, max;
		
    Scanner sc = new Scanner (System.in);
		
    System.out.println ("Enter start of range:");
		
    min = sc.nextInt ();
		
    System.out.println ("Enter end of range:");
		
    max = sc.nextInt ();
		
    int num = ran.nextInt (max - min + 1) + min;
		
    System.out.println ("Random Number between given range is " + num);
		

	}


}