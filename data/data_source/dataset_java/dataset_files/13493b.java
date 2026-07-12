public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int a = 200, b = 2000, c = 20000, minV = b, maxV = a, num;
		
    Random rand = new Random ();
		
    for(int t = 0;
		 t < c;
		 t++) {
		
        num = a + (int)(rand.nextDouble() * b);
			
        if (num < a || num > b) System.err.println("Value Not In Range: " + num);
			
        else System.out.println(num);
			
        minV = Math.min(minV, num);
			 maxV = Math.max(maxV, num);
			
    
		}
    System.out.println("Generated " + c +" numbers from " + minV + " to " + maxV);
		

	}


}