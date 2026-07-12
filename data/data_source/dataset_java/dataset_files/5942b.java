public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Scanner input = new Scanner (System.in);
		
    String number = "";
		
    int a, accumulator = 0;
		
    System.out.println ("Enter a number");
		
    number = input.nextLine ();
		
    for (int counter = 0;
		
    counter < number.length ();
		 counter ++)  {
		
        a = Integer.parseInt (number.substring (counter, counter + 1));
			
        accumulator += (a % 2 != 0 || a == 1) ? a : 0;
			
    
		}
    System.out.println ("The sum is " + accumulator);
		

	}


}