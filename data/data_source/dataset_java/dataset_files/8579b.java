public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Random ran = new Random ();
		
    int min, max;
		
    Scanner sc = new Scanner (System.in);
		
    System.out.println ("Please enter the lower and upper limits (in order) of the range for the random number:");
		
    min = sc.nextInt ();
		
    max = sc.nextInt ();
		
    int num = (int)(ran.nextDouble() * (max - min + 1)) + min;
		
    System.out.println ("Random number between given range is " + num);
		

	}


}