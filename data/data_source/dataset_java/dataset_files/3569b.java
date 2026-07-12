public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int a = 100;
		
    int b = 1000;
		
    int small = b;
		
    int big = a;
		
    int count = 100000;
		
    Random random = new Random ();
		
    while (count > 0)  {
		
        int nextInt = (int) ((Math.abs (random.nextDouble ()) * (b - a))) + a;
			
        if (nextInt < a || nextInt > b)  {
			
            System.err.println ("number not in range :" + nextInt);
				
        
			} else  {
			
            System.out.println (nextInt);
				
        
			}
        if (nextInt < small)  {
			
            small = nextInt;
				
        
			}
        if (nextInt > big)  {
			
            big = nextInt;
				
        
			}
        count--;
			
    
		}
    System.out.println ("Generated " + (100000 - count) + " numbers from " + small + " to " + big);
		

	}


}