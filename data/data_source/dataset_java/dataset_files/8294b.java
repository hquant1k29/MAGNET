public class GPTCloneBench  {

public static void main (String [] argv)  {
	
    final float z = 123456789;
		
    float newZ = z;
		
    final double originalExp = Math.floor (Math.exp(z));
		
    final int remove = (int) Math.pow (10, originalExp);
		
    while (originalExp == Math.floor (Math.exp(newZ)))  {
		
    newZ -= remove;
			
    
		}
    System.out.println (newZ);
		

	}


}