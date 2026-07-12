public class GPTCloneBench  {

 
public String renderName(String value)  {
	
    StringBuilder resultBuilder = new StringBuilder();
		
    String head, tail;
		
    if (value.length() < findMidPoint())  {
		
        head = "";
			
        tail = value;
			
    
		} else  {
		
        int idx = value.length() - findMidPoint();
			
        head = value.substring(0, idx);
			
        tail = value.substring(idx);
			
    
		}
    String headName = headProcessor().getName(head);
		
    String tailName = tailProcessor().getName(tail);
		
    if (!headName.isEmpty())  {
		
        resultBuilder.append(headName).append(SEPARATOR).append(getToken());
			
        if (!tailName.isEmpty())  {
			
            resultBuilder.append(SEPARATOR);
				
        
			}
    
		}
    if (!tailName.isEmpty())  {
		
        resultBuilder.append(tailName);
			
    
		}
    return resultBuilder.toString();
		

	}


}