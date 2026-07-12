public class GPTCloneBench  {

 public static void main (String [] args) {
	
    String str = "aaabbbbbaccc";
		
    char arr[] = str.toCharArray();
		
    String result = "";
		
    int counter = 1;
		
    for (int i= 0;
		 i < str.length();
		 i++)  {
		
        if (i < arr.length-1) {
			
            if (arr[i] == arr[i+1]) {
				
                counter++;
					
            
				}
            else  {
				
                result = result + arr[i] + counter;
					
                counter = 1;
					
            
				}
        
			}
        else  {
			
            result = result + arr[i] + counter;
				
        
			}
    
		}
    System.out.println("result is = "+result);
		

	}


}