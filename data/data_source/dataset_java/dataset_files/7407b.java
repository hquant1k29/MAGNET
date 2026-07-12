public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Random ran = new Random ();
		
    int min, max;
		
    Scanner sc = new Scanner (System.in);
		
    System.out.println ("Please enter two numbers to determine the min and max range:");
		
    min = sc.nextInt ();
		
    max = sc.nextInt ();
		
    int range = max - min;
		
    int num = ran.nextInt(range) + min;
		
    System.out.println ("Random Number between given range is " + num);
		

	}


}