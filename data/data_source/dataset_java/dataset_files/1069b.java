public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Random ran = new Random ();
		
    int min, max;
		
    Scanner scr = new Scanner (System.in);
		
    System.out.print("Provide the lower limit for the range: ");
		
    min = scr.nextInt();
		
    System.out.print("Provide the upper limit for the range: ");
		
    max = scr.nextInt();
		
    int num = ran.nextInt(max-min + 1) + min;
		
    System.out.println("The generated random number between the given range is: " + num);
		

	}


}