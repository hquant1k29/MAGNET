public class GPTCloneBench  {

 public static void main (String [] argv)  {
	
        final int x = 123456789;
		
        int newX = x;
		
        int length = String.valueOf(x).length();
		
        int getRidOf = Integer.parseInt(String.valueOf(x).substring(0,1));
		
        for (int i = 0;
		 i < length - 1;
		 i++) {
		
            newX = (newX - (getRidOf * (int)Math.pow(10, (length-i-1))));
			
        
		}
        System.out.println(newX);
		

	}


}