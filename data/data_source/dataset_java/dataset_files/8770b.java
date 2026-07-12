public class GPTCloneBench  {

   public static void main (String [] args) {
	
        String string = "aaabbbbbaccc";
		
        String result = "";
		
        int startIndex = 0;
		
        for (int i = 0;
		 i < string.length ();
		 i ++) {
		
            int counter = 0;
			
            for (int j = startIndex;
			 j < string.length ();
			 j ++) {
			
                if (string.charAt (i) == string.charAt (j)) {
				
                    counter ++;
					
                
				}
            
			}
            result = result + string.charAt (i) + counter;
			
            string = string.replaceAll (String.valueOf (string.charAt (i)), "");
			
            startIndex = 0;
			
        
		}
        System.out.println ("result is = " + result);
		

	}


}