public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int a = 100;
		
    int b = 1000;
		
    int minValue = b;
		
    int maxValue = a;
		
    int count = 100000;
		
    Random random = new Random ();
		
    while (count > 0)  {
		
        int next = (int) ((Math.abs (random.nextDouble ()) * (b - a))) + a;
			
        if (next < a || next > b)  {
			
            System.err.println ("number not in range :" + next);
				
        
			} else  {
			
            System.out.println (next);
				
        
			}
        if (next < minValue)  {
			
            minValue = next;
				
        
			}
        if (next > maxValue)  {
			
            maxValue = next;
				
        
			}
        count--;
			
    
		}
    System.out.println ("Created " + (100000 - count) + " random numbers from " + minValue + " through " + maxValue);
		

	}


}