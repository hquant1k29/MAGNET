public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int a = 100;
		
    int b = 1000;
		
    int leastNumber = b;
		
    int highestNumber = a;
		
    int count = 100000;
		
    Random random = new Random ();
		
    while (count > 0)  {
		
        int next = (int) ((Math.abs (random.nextDouble ()) * (b - a))) + a;
			
        if (next < a || next > b)  {
			
            System.err.println ("number not in range :" + next);
				
        
			} else  {
			
            System.out.println (next);
				
        
			}
        if (next < leastNumber)  {
			
            leastNumber = next;
				
        
			}
        if (next > highestNumber)  {
			
            highestNumber = next;
				
        
			}
        count--;
			
    
		}
    System.out.println ("Generated " + (100000 - count) + " random numbers with a range of " + leastNumber + " to " + highestNumber);
		

	}


}