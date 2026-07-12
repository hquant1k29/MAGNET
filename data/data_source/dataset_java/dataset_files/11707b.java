public class GPTCloneBench  {

public String getName(String inputValue)  {
	
    boolean negativeFlag = inputValue.startsWith("-");
		
    if (negativeFlag)  {
		
        inputValue = inputValue.substring(1);
			
    
		}
    int dotIndex = inputValue.indexOf(".");
		
    String decimalValue = dotIndex >= 0 ? inputValue.substring(dotIndex + 1) : null;
		
    inputValue = dotIndex >= 0 ? inputValue.substring(0, dotIndex) : inputValue;
		
    String name = processor.getName(inputValue).isEmpty() ? ZERO_TOKEN : processor.getName(inputValue);
		
    name = negativeFlag ? MINUS + SEPARATOR + name : name;
		
    if (decimalValue != null && !decimalValue.isEmpty())  {
		
        String zeroDecimalValue = decimalValue.replaceAll(".", "0");
			
        if (decimalValue.equals(zeroDecimalValue))  {
			
            name += SEPARATOR + UNION_AND + SEPARATOR + "zero" + SEPARATOR + SCALE.getName(-decimalValue.length());
				
        
			} else  {
			
            name += SEPARATOR + UNION_AND + SEPARATOR + processor.getName(decimalValue) + SEPARATOR + SCALE.getName(-decimalValue.length());
				
        
			}
    
		}
    return name;
		

	}


}