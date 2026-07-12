public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Scanner input = new Scanner (System.in);
		
    String number = "";
		
    int a = 0, total = 0;
		
    boolean even = false;
		
    System.out.println ("Enter a number");
		
    number = input.nextLine ();
		
    int counter = 0;
		
    while(counter < number.length ()) {
		
        a = Integer.parseInt (number.substring (counter, counter + 1));
			
        if (a % 2 != 0 || a == 1)  {
			
            even = false;
				
            total += a;
				
        
			}
        counter++;
			
    
		}
    System.out.println ("The sum is " + total);
		

	}


}