public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int a = 100;
		
    int b = 1000;
		
    int lowests = b;
		
    int highests = a;
		
    int count = 100000;
		
    Random random = new Random ();
		
    while (count > 0)  {
		
        int next = (int) ((Math.abs (random.nextDouble ()) * (b - a))) + a;
			
        if (next < a || next > b)  {
			
            System.err.println ("number not in range :" + next);
				
        
			} else  {
			
            System.out.println (next);
				
        
			}
        if (next < lowests)  {
			
            lowests = next;
				
        
			}
        if (next > highests)  {
			
            highests = next;
				
        
			}
        count--;
			
    
		}
    System.out.println ("Generated " + (100000 - count) + " numbers from " + lowests + " up to " + highests);
		

	}


}