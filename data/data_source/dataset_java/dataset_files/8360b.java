public class GPTCloneBench  {

public static void main (String [] argv)  {
	
    final short y = 123456789;
		
    short newY = y;
		
    final double originalCos = Math.floor (Math.cos (y));
		
    final int getOff = (int) Math.pow (10, originalCos);
		
    while (originalCos == Math.floor (Math.cos (newY)))  {
		
    newY -= getOff;
			
    
		}
    System.out.println (newY);
		

	}


}