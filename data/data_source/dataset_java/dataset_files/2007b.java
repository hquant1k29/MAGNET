public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int a = 100;
		
    int b = 1000;
		
    int lowest = b;
		
    int highest = a;
		
    int numof = 100000;
		
    Random rand = new Random ();
		
    for (int i = 0;
		
    i < numof;
		 i ++)  {
		
        int num = (int) ((Math.abs (rand.nextDouble ()) * (b - a))) + a;
			
        if (num < a || num > b)  {
			
            System.err.println ("number not in range :" + num);
				
        
			} else  {
			
            System.out.println (num);
				
        
			}
        if (num < lowest)  {
			
            lowest = num;
				
        
			}
        if (num > highest)  {
			
            highest = num;
				
        
			}
    
		}
    System.out.println ("Created " + numof + " numbers from " + lowest + " to " + highest);
		

	}


}