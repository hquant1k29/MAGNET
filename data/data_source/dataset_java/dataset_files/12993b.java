public class GPTCloneBench  {

 public static void main (String [] args) {
	
    String str = "aaabbbbbaccc";
		
    int counter = 1;
		
    String result = "";
		
    for (int i = 0;
		 i < str.length();
		 i++) {
		
        if (i == str.length() - 1)  {
			 // Last character
            result = result + str.charAt(i) + counter;
				 
        
			} else if (str.charAt(i) != str.charAt(i+1)) {
			 //Character mismatch
            result = result + str.charAt(i) + counter;
				
            counter = 1;
				 
        
			} else  {
			 //Character match
            counter++;
				
        
			}
    
		}
    System.out.println("result is = "+result);
		

	}


}