public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Random ran = new Random ();
		
    int min, max;
		
    Scanner sc = new Scanner (System.in);
		
    System.out.println ("Enter minimum value:");
		
    min = sc.nextInt ();
		
    System.out.println ("Enter maximum value:");
		
    max = sc.nextInt ();
		
    int num = min + ran.nextInt(max-min);
		
    System.out.println ("Random Number between given range is " + num);
		

	}


}