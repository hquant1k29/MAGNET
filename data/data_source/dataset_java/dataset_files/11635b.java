public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    boolean[] repeat = new boolean[128];
		 
    String name = "AnuvratAnuvra";
		 
    char[] arr = name.toCharArray ();
		 
    for (char val : arr)  {
		 
        if (repeat[val] == false)  {
			 
            repeat[val] = true;
				
        
			}
        else  {
			
            System.out.println(val + " : 2");
				 
        
			} 
    
		}

	}


}