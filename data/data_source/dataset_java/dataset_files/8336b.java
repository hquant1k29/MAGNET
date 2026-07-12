public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int count = 0;
		
    String str = "hi this is is is line";
		
    for (int i = 0;
		 i < str.length();
		 i++)  {
		
        if(str.substring(i, i+2).equalsIgnoreCase("is"))  {
			
            count++;
				
        
			}
    
		}
    System.out.println (count);
		

	}


}