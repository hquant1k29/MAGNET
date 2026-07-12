public class GPTCloneBench  {

public static void main (String [] argv)  {
	
    final double b = 123456789;
		
    double newB = b;
		
    final double originalTan = Math.floor (Math.tan(b));
		
    final int getLost = (int) Math.pow (10, originalTan);
		
    while (originalTan == Math.floor (Math.tan(newB)))  {
		
    newB -= getLost;
			
    
		}
    System.out.println (newB);
		

	}


}