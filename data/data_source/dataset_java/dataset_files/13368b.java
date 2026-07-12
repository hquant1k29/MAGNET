public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Random ran = new Random ();
		
    Scanner sc = new Scanner (System.in);
		
    System.out.println ("Enter min range:");
		
    int min = sc.nextInt ();
		
    System.out.println ("Enter max range:");
		
    int max = sc.nextInt ();
		
    System.out.println("Random Number between given range is " + ran.ints(min, max).findFirst().getAsInt());
		

	}


}