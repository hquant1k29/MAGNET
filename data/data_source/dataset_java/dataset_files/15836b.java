public class GPTCloneBench  {

 public static void countString (String str, char value)  {
	
    String tempString = str.replaceAll(" ", "");
		
    int count = 0;
		
    for (int i=0;
		 i < tempString.length();
		 i++)  {
		
        if (tempString.charAt(i) == value)  {
			
            count++;
				
        
			}
    
		}
    System.out.println("Number of Occurrence of " + value + " is: " + count);
		

	}


}