public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int a = 100;
		
    int b = 1000;
		
    int min = b;
		
    int max = a;
		
    int count = 100000;
		
    Random random = new Random ();
		
    while (count > 0)  {
		
        int nextValue = (int) ((Math.abs (random.nextDouble ()) * (b - a))) + a;
			
        if (nextValue < a || nextValue > b)  {
			
            System.err.println ("number not in range :" + nextValue);
				
        
			} else  {
			
            System.out.println (nextValue);
				
        
			}
        if (nextValue < min)  {
			
            min = nextValue;
				
        
			}
        if (nextValue > max)  {
			
            max = nextValue;
				
        
			}
        count--;
			
    
		}
    System.out.println ("Generated " + (100000 - count) + " numbers from " + min + " to " + max);
		

	}


}