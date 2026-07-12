public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    String val1 = "108", val2 = "84";
		
    int computation = 0;
		
    for (int i = 0;
		 i < val1.length();
		 i ++)  {
		
        for (int j = 0;
			 j < val2.length();
			 j ++)  {
			
            computation += (val1.charAt(i) - '0') * (val2.charAt(j) - '0') * (int) Math.pow (10, val1.length()+val2.length()-i-j-2);
				
        
			}
    
		}
    System.out.println (computation);
		

	}


}