public class GPTCloneBench  {

 
public String generateName(String inputString)  {
	
    StringBuilder sBuilder = new StringBuilder();
		
    String front, back;
		
    if (inputString.length() < partitionIndex())  {
		
        front = "";
			
        back = inputString;
			
    
		} else  {
		
        int index = inputString.length() - partitionIndex();
			
        front = inputString.substring(0, index);
			
        back = inputString.substring(index);
			
    
		}
    String frontName = frontProcessor().getName(front);
		
    String backName = backProcessor().getName(back);
		
    if (!frontName.isEmpty())  {
		
        sBuilder.append(frontName).append(SEPARATOR).append(getToken());
			
        if (!backName.isEmpty())  {
			
            sBuilder.append(SEPARATOR);
				
        
			}
    
		}
    if (!backName.isEmpty())  {
		
        sBuilder.append(backName);
			
    
		}
    return sBuilder.toString();
		

	}


}