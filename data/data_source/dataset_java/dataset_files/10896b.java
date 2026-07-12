public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    String str = "aaabbbbbaccc";
		
    char array[] = str.toCharArray();
		
    int counter;
		
    String result = "";
		
    for (int i=0;
		 i<array.length;
		 i++)  {
		
        counter = 1;
			
        for (int j=i+1;
			 j<array.length;
			 j++)  {
			
            if (array[i] == array[j])  {
				
                counter++;
					
                array[j] = 0;
					
            
				}
        
			}
        result = result + array[i] + counter;
			 
        array[i] = 0;
			
    
		}
    System.out.println("result is = "+result);
		

	}


}