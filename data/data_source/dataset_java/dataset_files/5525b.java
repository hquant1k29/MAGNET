public class GPTCloneBench  {

public static void main (String [] args)  {
	
    java.util.Random ran = new java.util.Random ();
		
    int min, max;
		
    java.util.Scanner sc = new java.util.Scanner (System.in);
		
    System.out.println ("Enter min range:");
		
    min = sc.nextInt ();
		
    System.out.println ("Enter max range:");
		
    max = sc.nextInt ();
		
    int num = min + ran.nextInt(max - min);
		
    System.out.println ("Random Number between given range is " + num);
		  

	}


}