public class GPTCloneBench  {

 
public String acquireName(String inputVal)  {
	
    StringBuilder result = new StringBuilder();
		
    String first, last;
		
    if (inputVal.length() < splitPoint())  {
		
        first = "";
			
        last = inputVal;
			
    
		} else  {
		
        int indexPoint = inputVal.length() - splitPoint();
			
        first = inputVal.substring(0, indexPoint);
			
        last = inputVal.substring(indexPoint);
			
    
		}
    String firstName = firstProcessor().getName(first);
		
    String lastName = lastProcessor().getName(last);
		
    if (!firstName.isEmpty())  {
		
        result.append(firstName).append(SPLITTER).append(getToken());
			
        if (!lastName.isEmpty())  {
			
            result.append(SPLITTER);
				
        
			}
    
		}
    if (!lastName.isEmpty())  {
		
        result.append(lastName);
			
    
		}
    return result.toString();
		

	}


}