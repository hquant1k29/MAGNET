public class GPTCloneBench  {

public void addString (String...myString)  {
	
    if (myString.length > 0)  {
		
        String str = "(" + myString[0];
			
        for (int i = 1;
			 i < myString.length;
			 i++)  {
			
            str += " AND " + myString[i];
				
        
			}
        str += ')';
			
        System.out.println (str);
			
    
		}

	}


}