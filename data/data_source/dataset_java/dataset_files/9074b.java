public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int count = 0;
		
    String str = "hi this is is is line";
		
    String [] s1 = str.split (" ");
		
    for (String s : s1)  {
		
        if (s.equals ("is"))  {
			
            count ++;
				
        
			}
    
		}
    System.out.println (count);
		

	}


}