public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String str = "aaabbbbbaccc";
		
    int counter;
		
    String answer = "";
		
    int x = 0;
		
    while (x < str.length ())  {
		
        counter = 1;
			
        for (int y = x + 1;
			
        y < str.length ();
			 y++)  {
			
            System.out.println ("string length =" + str.length ());
				
            if (str.charAt (x) == str.charAt (y))  {
				
                counter ++;
					
            
				}
        
			}
        answer = answer + str.charAt (x) + counter;
			
        str = str.replaceAll (String.valueOf (str.charAt (x)), "");
			
    
		}
    System.out.println ("answer is = " + answer);
		

	}


}