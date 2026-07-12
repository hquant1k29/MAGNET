public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int min, max;
		
    Scanner sc = new Scanner (System.in);
		
    System.out.println ("Enter min range:");
		
    min = sc.nextInt ();
		
    System.out.println ("Enter max range:");
		
    max = sc.nextInt ();
		
    Random ran = new Random();
		
    int randomNumber = (min + 1) + ran.nextInt(max - min - 1);
		
    System.out.println ("Random Number between given range is " + randomNumber);
		

	}


}