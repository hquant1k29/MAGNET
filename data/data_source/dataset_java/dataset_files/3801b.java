public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Random ran = new Random ();
		
    int min, max;
		
    Scanner input = new Scanner (System.in);
		
    System.out.print("Enter the lower limit : ");
		
    min = input.nextInt();
		
    System.out.print("Enter the upper limit : ");
		
    max = input.nextInt();
		
    int num = ran.nextInt(max-min + 1) + min;
		
    System.out.println("The random number between the given range is " + num);
		

	}


}