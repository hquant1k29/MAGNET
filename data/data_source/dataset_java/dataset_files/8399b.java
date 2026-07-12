public class GPTCloneBench  {

public static void main (String [] argv)  {
	
    final double l = 123456789;
		
    double newL = l;
		
    final double originalRoud = Math.floor (Math.rint(l));
		
    final int pull = (int) Math.pow (10, originalRoud);
		
    while (originalRoud == Math.floor (Math.rint(newL)))  {
		
    newL -= pull;
			
    
		}
    System.out.println (newL);
		

	}


}