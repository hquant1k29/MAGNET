public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Random ran = new Random ();
		
    int min, max;
		
    Scanner s = new Scanner (System.in);
		
    System.out.print("Please enter the lower bound of the range: ");
		
    min = s.nextInt();
		
    System.out.print("Please enter the upper bound of the range: ");
		
    max = s.nextInt();
		
    int num = ran.nextInt(max-min + 1) + min;
		
    System.out.println("A randomly generated number between the given range is " + num);
		

	}


}