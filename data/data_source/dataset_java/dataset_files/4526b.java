public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Random ran = new Random ();
		
    int min, max;
		
    Scanner scanner = new Scanner (System.in);
		
    System.out.print("Set the lower boundary for the random number generator: ");
		
    min = scanner.nextInt();
		
    System.out.print("Set the upper boundary for the random number generator: ");
		
    max = scanner.nextInt();
		
    int num = ran.nextInt(max - min + 1) + min;
		
    System.out.println("A random number between the given range is: " + num);
		

	}


}