public class GPTCloneBench  {

 public static void main (String [] args) {
	
    Random ran = new Random ();
		
    int min, max;
		
    Scanner sc = new Scanner (System.in);
		
    System.out.println ("Please provide lower and upper bounds of the range:");
		
    min = sc.nextInt ();
		
    max = sc.nextInt ();
		
    int range = max - min + 1;
		
    int num = (int)(ran.nextDouble() * range) + min;
		
    System.out.println ("Random number between given range is " + num);
		

	}


}