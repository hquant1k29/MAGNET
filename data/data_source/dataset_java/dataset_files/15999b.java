public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int min = 100, max = 1000, n = 100000, lower = max, upper = min, nextNum;
		
    Random randGenerator = new Random ();
		
    for (int i=0;
		 i<n;
		 i++)  {
		
        nextNum = min + (int)(Math.random() * ((max - min) + 1));
			
        if (nextNum < min || nextNum > max) System.err.println ("Not In Range: " + nextNum);
			
        else System.out.println (nextNum);
			
        if (nextNum < lower) lower = nextNum;
			
        if (nextNum > upper) upper = nextNum;
			
    
		}
    System.out.println ("Produced " + n + " numbers from " + lower + " to " + upper);
		

	}


}