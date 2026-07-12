public class GPTCloneBench  {

 public static void countString (String str, char value)  {
	
    String[] arr = str.split("");
		
    int count = 0;
		
    for (String s : arr)  {
		
        if (s.charAt(0) == value)  {
			
            count++;
				
        
			}
    
		}
    System.out.println("Number of Occurrence of " + value + " is: " + count);
		

	}


}