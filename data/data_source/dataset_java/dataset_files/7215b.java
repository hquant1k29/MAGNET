public class GPTCloneBench  {

 
public String fetchName(String val)  {
	
    StringBuilder sb = new StringBuilder();
		
    String first, second;
		
    if (val.length() < divide())  {
		
        first = "";
			
        second = val;
			
    
		} else  {
		
        int idx = val.length() - divide();
			
        first = val.substring(0, idx);
			
        second = val.substring(idx);
			
    
		}
    String firstName = getFirst().getName(first);
		
    String secondName = getSecond().getName(second);
		
    if (!firstName.equals(""))  {
		
        sb.append(firstName).append(SEP).append(getToken());
			
        if (!secondName.equals(""))  {
			
            sb.append(SEP);
				
        
			}
    
		}
    if (!secondName.equals(""))  {
		
        sb.append(secondName);
			
    
		}
    return sb.toString();
		

	}


}