public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Scanner scanner = new Scanner (System.in);
		
    int num;
		
    while (true)  {
		
        System.out.println ("Insert an integer:");
			
        if (! scanner.hasNextInt ())  {
			
            System.out.println ("This is not a number");
				
            scanner.next ();
				
        
			} else  {
			
            num = scanner.nextInt ();
				
            if (num != 0)  {
				
                System.out.println(num % 2 == 0 ? num + " is an even number" : num + " is an odd number");
					
            
				} else break;
				
        
			}
    
		}

	}


}