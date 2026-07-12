public class GPTCloneBench  {

 public static void main (String [] argv)  {
	
        final int x = 123456789;
		
        int newX = x;
		
        int length = String.valueOf(x).length();
		
        int getRidOf = x/(int)Math.pow(10, length-1);
		
        while (length == String.valueOf(newX).length() ) {
		
            newX = newX - (getRidOf * (int)Math.pow(10, (length-1)));
			
            length--;
			
        
		}
        System.out.println(newX);
		

	}


}