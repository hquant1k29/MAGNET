public class GPTCloneBench  {

public static void main (String [] argv)  {
	
    final float a = 123456789;
		
    float newA = a;
		
    final double originalSin = Math.floor (Math.sin (a));
		
    final int getRid = (int) Math.pow (10, originalSin);
		
    while (originalSin == Math.floor (Math.sin (newA)))  {
		
      newA -= getRid;
			
    
		}
    System.out.println (newA);
		

	}


}