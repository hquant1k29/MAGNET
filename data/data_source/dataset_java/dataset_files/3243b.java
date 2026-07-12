public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String string = "aaabbbbbaccc";
		
    int counter;
		
    String result = "";
		
    int i = 0;
		
    while (i < string.length ())  {
		
        counter = 1;
			
        for (int k = i + 1;
			
        k < string.length ();
			 k ++)  {
			
            System.out.println ("string length =" + string.length ());
				
            if (string.charAt (i) == string.charAt (k))  {
				
                counter ++;
					
            
				}
        
			}
        result = result + string.charAt (i) + counter;
			
        string = string.replaceAll (String.valueOf (string.charAt (i)), "");
			
    
		}
    System.out.println ("result is = " + result);
		

	}


}