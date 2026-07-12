public class GPTCloneBench  {

 public static void main(String [] args) {
	
    String string = "aaabbbbbaccc";
		
    int counter;
		
    char ch ;
		
    String result = "";
		
    for(int i = 0;
		 i < string.length();
		 i++) {
		
        ch = string.charAt(i);
			
        counter = 1;
			
        for(int j = i + 1;
			 j < string.length();
			 j++) {
			
            if(string.charAt(i) == string.charAt(j)) {
				
                counter++;
					
                string = string.substring(0, j) + string.substring(j + 1);
					
            
				}
        
			}
        result = result + ch + counter;
			
    
		}
    System.out.println("result is = "+result);
		

	}


}