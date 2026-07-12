public class GPTCloneBench  {

 public static void main (String [] args) {
	
        String string = "aaabbbbbaccc";
		
        int totalLength = string.length ();
		
        String result = "";
		
        for (int i = 0;
		 i < totalLength;
		 i ++) {
		
            int counter = 0;
			
            for (int j = 0;
			 j < totalLength;
			 j ++) {
			
                if (string.charAt (i) == string.charAt (j)) {
				
                    counter ++;
					
                
				}
            
			}
            result = result + string.charAt (i) + counter;
			
            string = string.replaceAll (String.valueOf (string.charAt (i)), "");
			
        
		}
        System.out.println ("result is = " + result);
		

	}


}