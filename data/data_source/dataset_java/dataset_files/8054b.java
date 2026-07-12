public class GPTCloneBench  {

  public static void main (String [] args) {
	
        String string = "aaabbbbbaccc";
		
        int totalLength = string.length ();
		
        String result = "";
		
        int beginIndex = 0;
		
        while (beginIndex < totalLength) {
		
            int counter = 1;
			
            for (int i = beginIndex+1;
			 i < totalLength ;
			 i++) {
			
                if (string.charAt (beginIndex) == string.charAt (i)) {
				
                    counter ++;
					
                
				}
            
			}
            result = result + string.charAt (beginIndex) + counter;
			
            string = string.replaceAll (String.valueOf (string.charAt (beginIndex)), "");
			
            beginIndex ++;
			
        
		}
        System.out.println ("result is = " + result);
		

	}


}