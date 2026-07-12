public class GPTCloneBench  {

  public static void main (String [] args) {
	
        String string = "aaabbbbbaccc";
		
        int totalLength = string.length ();
		
        String result = "";
		
        int startIndex = 0;
		
        while (startIndex < totalLength) {
		
            int count = 0;
			
            for (int i = startIndex;
			 i < totalLength;
			 i++) {
			
                if (string.charAt(startIndex) == string.charAt (i)) {
				
                    count ++;
					
                
				}
            
			}
            result = result + string.charAt (startIndex) + count;
			
            string = string.replaceAll (String.valueOf (string.charAt (startIndex)), "");
			
            startIndex ++;
			
        
		}
        System.out.println ("result is = " + result);
		

	}


}