public class GPTCloneBench  {

  public static void main (String [] args) {
	
        String string = "aaabbbbbaccc";
		
        int length = string.length ();
		
        String result = "";
		
        for (int i = 0;
		 i < length;
		 i ++) {
		
            int counter = 1;
			
            for (int j = i + 1;
			 j < length;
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