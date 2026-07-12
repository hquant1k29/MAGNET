public class GPTCloneBench  {

public static void main (String [] argv)  {
	
    final double i = 123456789;
		
    double newI = i;
		
    final double originalCbrt = Math.floor (Math.cbrt(i));
		
    final int subtract = (int) Math.pow (10, originalCbrt);
		
    while (originalCbrt == Math.floor (Math.cbrt(newI)))  {
		
    newI -= subtract;
			
    
		}
    System.out.println(newI);
		

	}


}