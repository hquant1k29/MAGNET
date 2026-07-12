public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Random ran = new Random ();
		
    int min, max;
		
    Scanner in = new Scanner (System.in);
		
    System.out.print("Enter lower limit: ");
		
    min = in.nextInt();
		
    System.out.print("Enter upper limit: ");
		
    max = in.nextInt();
		
    int num = ran.nextInt(max - min + 1) + min;
		
    System.out.println("A random number between the given range is: " + num);
		

	}


}