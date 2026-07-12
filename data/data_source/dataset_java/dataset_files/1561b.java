public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int a = 100;
		
    int b = 1000;
		
    int leasts = b;
		
    int biggests = a;
		
    int count = 100000;
		
    Random random = new Random ();
		
    for (int i = count;
		 i > 0;
		 i--)  {
		
        int nextNum = (int) ((Math.abs (random.nextDouble ()) * (b - a))) + a;
			
        if (nextNum < a || nextNum > b)  {
			
            System.err.println ("number not in range :" + nextNum);
				
        
			} else  {
			
            System.out.println (nextNum);
				
        
			}
        if (nextNum < leasts)  {
			
            leasts = nextNum;
				
        
			}
        if (nextNum > biggests)  {
			
            biggests = nextNum;
				
        
			}
    
		}
    System.out.println ("Generated " + count + " numbers between" + leasts + " and " + biggests);
		

	}


}