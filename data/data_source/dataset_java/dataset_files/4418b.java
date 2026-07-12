public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Random ran = new Random ();
		
    int min, max;
		
    Scanner inp = new Scanner (System.in);
		
    System.out.print("Enter the start of the range: ");
		
    min = inp.nextInt();
		
    System.out.print("Enter the end of the range: ");
		
    max = inp.nextInt();
		
    int num = ran.nextInt(max-min + 1) + min;
		
    System.out.println("A random number between the given range is: " + num);
		

	}


}