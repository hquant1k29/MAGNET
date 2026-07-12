public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int a = 100;
		
    int b = 1000;
		
    int lowest = b;
		
    int highest = a;
		
    int num = 100000;
		
    Random random = new Random ();
		
    for (int i = 0;
		
    i < num;
		 i ++)  {
		
        int next = (int) ((Math.abs (random.nextDouble ()) * (b - a))) + a;
			
        if (next < a || next > b)  {
			
            System.err.println ("number not in range :" + next);
				
        
			} else  {
			
            System.out.println (next);
				
        
			}
        if (next < lowest)  {
			
            lowest = next;
				
        
			}
        if (next > highest)  {
			
            highest = next;
				
        
			}
    
		}
    System.out.println ("Generated " + num + " numbers from " + lowest + " to " + highest);
		

	}


}