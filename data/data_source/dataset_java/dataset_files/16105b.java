public class GPTCloneBench  {

 public String getName (String userInput)  {
	
    int decimalIndex = userInput.indexOf(".");
		
    String decimalValue = null;
		
    String name;
		
    boolean negative = userInput.startsWith(minus);
		    if (negative)  {
		
        userInput = userInput.substring(1);
			
    
		}    if (decimalIndex >= 0)  {
		
        decimalValue = userInput.substring(decimalIndex + 1);
			
        userInput = userInput.substring(0, decimalIndex);
			
    
		}    name = processor.getName(userInput);
		    if (name.equals(""))  {
		
        name = "zero";
			
    
		} else if (negative)  {
		
        name = MINUS + SEPARATOR + name;
			
    
		}    if (decimalValue != null && !decimalValue.equals(""))  {
		
        String leadingZeros = "";
			
        int decimalLength = decimalValue.length();
			
        for (int i = 0;
			 i < decimalLength;
			 i++)  {
			
            leadingZeros = leadingZeros + "0";
				
        
			}
        if (decimalValue.equals(leadingZeros))  {
			
            name = name + SEPARATOR + UNION_AND + SEPARATOR + "zero" + SEPARATOR + SCALE.getName(-1 * decimalLength);
				
        
			}
        else  {
			
            name = name + SEPARATOR + UNION_AND + SEPARATOR + processor.getName(decimalValue) + SEPARATOR + SCALE.getName(-1 * decimalLength);
				
        
			}
    
		}
    return name;
		

	}


}