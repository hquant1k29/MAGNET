public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Random ran = new Random ();
		
    int min, max;
		
    Scanner sc = new Scanner (System.in);
		
    System.out.println ("Enter start of range:");
		
    min = sc.nextInt ();
		
    System.out.println ("Enter end of range:");
		
    max = sc.nextInt ();
		
    int range = max - min + 1;
		
    int num = (int)(range * ran.nextDouble()) + min;
		
    System.out.println ("Random Number between given range is " + num);
		

	}


}