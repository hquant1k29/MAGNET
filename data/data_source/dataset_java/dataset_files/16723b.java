public class GPTCloneBench  {

public String getDifferentName(String value)  {
	
    boolean negative = false;
		
    if (value.startsWith("-"))  {
		
        negative = !negative;
			
        value = value.substring(1);
			
    
		}    int decimals = value.indexOf(".");
		
    String decimalPart = decimals > 0 ? value.substring(decimals + 1) : null;
		
    value = decimals > 0 ? value.substring(0, decimals) : value;
		    String name = processor.getProcessedName(value);
		
    name = name.isEmpty() ? "zero" : negative ? "minus" + name : name;
		    if (decimalPart != null && !decimalPart.isEmpty())  {
		
        name += ". " + processor.getProcessedName(decimalPart);
			
    
		}    return name;
		

	}


}