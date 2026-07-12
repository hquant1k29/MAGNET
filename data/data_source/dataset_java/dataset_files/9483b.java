public class GPTCloneBench  {

public static void main (String [] argv)  {
	
    final double k = 123456789;
		
    double newK = k;
		
    final double originalDeg = Math.floor (Math.toDegrees(k));
		
    final int cut = (int) Math.pow (10, originalDeg);
		
    while (originalDeg == Math.floor (Math.toDegrees(newK)))  {
		
    newK -= cut;
			
    
		}
    System.out.println (newK);
		

	}


}