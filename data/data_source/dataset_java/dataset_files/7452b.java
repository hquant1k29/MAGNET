public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int min, max;
		
    Scanner sc = new Scanner (System.in);
		
    System.out.println ("Enter min range:");
		
    min = sc.nextInt ();
		
    System.out.println ("Enter max range:");
		
    max = sc.nextInt ();
		
    int range = max - min;
		
    int randomNumber = min + (int)(Math.random() * range);
		
    System.out.println ("Random Number between given range is " + randomNumber);
		

	}


}