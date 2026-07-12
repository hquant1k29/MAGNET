public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int a = 100;
		
    int b = 1000;
		
    int low = b;
		
    int high = a;
		
    int count = 100000;
		
    Random random = new Random ();
		
    while (count > 0)  {
		
        int nextNum = (int) ((Math.abs (random.nextDouble ()) * (b - a))) + a;
			
        if (nextNum < a || nextNum > b)  {
			
            System.err.println ("number not in range :" + nextNum);
				
        
			} else  {
			
            System.out.println (nextNum);
				
        
			}
        if (nextNum < low)  {
			
            low = nextNum;
				
        
			}
        if (nextNum > high)  {
			
            high = nextNum;
				
        
			}
        count--;
			
    
		}
    System.out.println ("Created " + (100000 - count) + " numbers in the range of " + low + " to " + high);
		

	}


}