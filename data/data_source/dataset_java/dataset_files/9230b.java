public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Random ran = new Random ();
		
    int min, max;
		
    Scanner sc = new Scanner (System.in);
		
    System.out.println ("Enter the range of numbers you want the random number to be between:");
		
    min = sc.nextInt ();
		
    max = sc.nextInt ();
		
    double num = min + (ran.nextDouble()*(max - min));
		
    System.out.println("Random number between given range is " + (int) num);
		

	}


}