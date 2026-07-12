public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Random ran = new Random ();
		
    Scanner sc = new Scanner (System.in);
		
    System.out.println ("Enter min range:");
		
    int min = sc.nextInt ();
		
    System.out.println ("Enter max range:");
		
    int max = sc.nextInt ();
		
    int num = ran.nextInt (max - min) + min;
		
    System.out.println ("Random Number between given range is " + num);
		

	}


}