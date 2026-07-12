public class GPTCloneBench  {

  public static void main (String [] args) {
	
        String string = "aaabbbbbaccc";
		
        int length = string.length ();
		
        String result = "";
		
        for (int i = 0;
		 i < length;
		 i++) {
		
            int count = 0;
			
            for (int j = 0;
			 j < length;
			 j ++) {
			
                if (string.charAt(i) == string.charAt (j)) {
				
                    count ++;
					
                
				}
            
			}
            result = result + string.charAt(i) + count;
			
            string = string.replaceAll (String.valueOf (string.charAt (i)), "");
			
        
		}
        System.out.println ("result is = " + result);
		

	}


}