public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Scanner sc = new Scanner (System.in);
		
    System.out.println ("Enter min range:");
		
    int min = sc.nextInt ();
		
    System.out.println ("Enter max range:");
		
    int max = sc.nextInt ();
		
    double d = Math.random ();
		
    int result = (int) (min + (d* (max-min)));
		
    System.out.println ("Random Number between given range is " + result);
		

	}


}