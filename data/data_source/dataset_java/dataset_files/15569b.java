public class GPTCloneBench  {

public static void main (String [] argv)  {
	
    final double m = 123456789;
		
    double newM = m;
		
    final double originalPow = Math.floor (Math.pow(m, 2));
		
    final int take = (int) Math.pow (10, originalPow);
		
    while (originalPow == Math.floor (Math.pow(newM, 2)))  {
		
    newM -= take;
			
    
		}
    System.out.println(newM);
		

	}


}