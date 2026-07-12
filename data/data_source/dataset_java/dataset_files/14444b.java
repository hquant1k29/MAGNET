public class GPTCloneBench  {

 public static void main(String [] args) {
	
    String str = "aaabbbbbaccc";
		
    String result = "";
		
    int counter;
		
    while(str.length()!=0) {
		
        counter = 1;
			
        char c = str.charAt(0);
			
        str = str.substring(1);
			
        while(str.contains(String.valueOf(c))) {
			
            counter++;
				
            str = str.substring(0,str.indexOf(c)) + str.substring(str.indexOf(c)+1);
				
        
			}
        result = result + c + counter;
			   
    
		}
    System.out.println("result is = "+result);
		

	}


}