public class GPTCloneBench  {

 public static void main (String [] argv)  {
	
        final int x = 123456789;
		
        int newX = x;
		
        int getRidOf = (int) (Math.log10(x) + 1);
		
        while (x > 0)  {
		
            newX -= (int) Math.pow(10, getRidOf-1);
			
            x = x / 10;
			
            getRidOf--;
			
        
		}
        System.out.println (newX);
		

	}


}