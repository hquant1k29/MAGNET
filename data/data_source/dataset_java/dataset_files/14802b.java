public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int[] charSet = new int[128];
		 
    String name = "AnuvratAnuvra";
		
    char [] arr = name.toCharArray ();
		
    for (char c : arr)  {
		
        int index = (int) c;
			  
         if (charSet[index] == 0)  {
			 
            charSet[index] += 1;
				 
        
			}  
        else  {
			  
            System.out.println(c + " : " + charSet[index] + 1);
				
        
			}  
    
		}

	}


}