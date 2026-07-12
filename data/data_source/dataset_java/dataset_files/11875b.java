public class GPTCloneBench  {

public String getName (String temp)  {
	
    boolean negative = temp.startsWith("-");
		
    temp = negative ? temp.substring(1) : temp;
		
    int dotIndex = temp.indexOf(".");
		
    String decimalPart = dotIndex >= 0 ? temp.substring(dotIndex + 1) : null;
		
    temp = dotIndex >= 0 ? temp.substring(0, dotIndex) : temp;
		
    String calculatedName = processor.getName(temp).isEmpty() ? ZERO_TOKEN : processor.getName(temp);
		
    calculatedName = negative ? MINUS + SEPARATOR + calculatedName : calculatedName;
		
    if (decimalPart != null && !decimalPart.isEmpty())  {
		
        String allZeros = decimalPart.replaceAll(".", "0");
			
        if (decimalPart.equals(allZeros))  {
			
            calculatedName += SEPARATOR + UNION_AND + SEPARATOR + "zero" + SEPARATOR + SCALE.getName(-decimalPart.length());
				
        
			} else  {
			
            calculatedName += SEPARATOR + UNION_AND + SEPARATOR + processor.getName(decimalPart) + SEPARATOR + SCALE.getName(-decimalPart.length());
				
        
			}
    
		}
    return calculatedName;
		

	}


}