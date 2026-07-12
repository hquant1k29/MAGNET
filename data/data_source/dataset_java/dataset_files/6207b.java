public class GPTCloneBench  {

 public static void main (String [] args)  {
	
   int min, max, num;
		
    Scanner sc = new Scanner (System.in);
		
    System.out.println ("Enter lower limit:");
		
    min = sc.nextInt ();
		
    System.out.println ("Enter upper limit:");
		
    max = sc.nextInt ();
		
    num = (int)(Math.random() * (max - min + 1)) + min;
		
    System.out.println("Random number between given range is: " + num);
		

	}


}