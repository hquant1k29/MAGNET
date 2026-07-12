public class GPTCloneBench  {

public static void main (String [] args)  {
	
    SplittableRandom ran = new SplittableRandom();
		
    System.out.println ("Enter min range:");
		
    int min = new Scanner(System.in).nextInt ();
		
    System.out.println ("Enter max range:");
		
    int max = new Scanner(System.in).nextInt ();
		
    System.out.println(("Random Number between given range is " + ran.nextInt(min, max)));
		

	}


}