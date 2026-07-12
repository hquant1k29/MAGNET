public class GPTCloneBench  {

public Object [] tokenizer (String value, char delimeter)  {
	
    List < String > list = new ArrayList < String > ();
		
    if (value.contains (delimeter))  {
		
        String [] strArr = value.split ("\\" + delimeter);
			
        for (String str : strArr)  {
			
            list.add (str);
				
            if (! list.contains (delimeter))  {
				
                list.add (delimeter);
					
            
				}
        
			}
    
		}
    Object [] newValues = list.toArray ();
		
    return newValues;
		

	}


}