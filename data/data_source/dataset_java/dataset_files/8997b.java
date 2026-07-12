public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Random ran = new Random ();
		
    int min, max;
		
    Scanner sc = new Scanner (System.in);
		
    System.out.println ("Please enter the lower and upper bounds of the range you would like:");
		
    min = sc.nextInt ();
		
    max = sc.nextInt ();
		
    int num = min + (int)(ran.nextDouble()*((max-min)+1));
		
    System.out.println ("Random number between given range is " + num);
		

	}


}