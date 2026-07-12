public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Random ran = new Random ();
		
    int min, max, num;
		
    Scanner sc = new Scanner (System.in);
		
    System.out.println ("Enter minimum range:");
		
    min = sc.nextInt ();
		
    System.out.println ("Enter maximum range:");
		
    max = sc.nextInt ();
		
    num = ran.nextInt (max - min + 1) + min;
		
    System.out.println ("Random Number between given range is " + num);
		

	}


}