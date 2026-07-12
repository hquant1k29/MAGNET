public class GPTCloneBench  {

public void addString (String...myString)  {
	
    String o = "(";
		
    for (int i = 0;
		 i< myString.length;
		 i++)  {
		
        o = o + myString[i];
			
        if (i != myString.length - 1)  {
			
            o = o + " AND ";
				
        
			}
    
		}
    o = o + ")";
		
    System.out.println (o);
		

	}


}