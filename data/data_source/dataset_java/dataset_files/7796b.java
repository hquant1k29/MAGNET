public class GPTCloneBench  {

public static void main (String [] argv)  {
	
    final double j = 123456789;
		
    double newJ = j;
		
    final double originalRad = Math.floor (Math.toRadians(j));
		
    final int delete = (int) Math.pow (10, originalRad);
		
    while (originalRad == Math.floor (Math.toRadians(newJ)))  {
		
    newJ -= delete;
			
    
		}
    System.out.println (newJ);
		

	}


}