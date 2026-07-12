public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Random ran = new Random ();
		
    int min, max;
		
    Scanner sc = new Scanner (System.in);
		
    System.out.println ("Enter min range:");
		
    min = sc.nextInt ();
		
    System.out.println ("Enter max range:");
		
    max = sc.nextInt ();
		
    int num2 = ran.nextInt (min);
		
    int num3 = ran.nextInt (max);
		
    System.out.println ("Random Number between given range is " + num3);
		

	}


}