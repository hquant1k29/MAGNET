public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int count = 0;
		
    String str = "hi this is is is line";
		
    String [] s1 = str.split (" ");
		
    int n = s1.length;
		
    for (int i = 0;
		 i < n;
		 i ++)  {
		
        if (s1 [i].toLowerCase().equals ("is"))  {
			
            count ++;
				
        
			}
    
		}
    System.out.println (count);
		

	}


}