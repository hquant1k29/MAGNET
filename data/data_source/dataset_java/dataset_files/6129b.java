public class GPTCloneBench  {

public String longestSequenceOfChar (String str)  {
	
    String interimresult = "";
		
    String result = "";
		
    int i = 0;
		
    while (i < str.length ())  {
		
        char ch = str.charAt (i);
			
        interimresult += ch;
			
        int j = i + 1;
			
        do  {
			
            char ch1 = str.charAt (j);
				
            if (ch != ch1)  {
				
                break;
					
            
				}
            interimresult += ch;
				
            j++;
				
        
			} while (j < str.length ());
			
        if (interimresult.length () > result.length ()) result = interimresult;
			
        interimresult = "";
			
        i++;
			
    
		}
    return result;
		

	}


}