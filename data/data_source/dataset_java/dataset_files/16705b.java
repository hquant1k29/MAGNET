public class GPTCloneBench  {

public String getName (String input)  {
	
    boolean isNegative = input.startsWith("-");
		
    if (isNegative)  {
		
        input = input.substring(1);
			
    
		}
    int pointIndex = input.indexOf(".");
		
    String fractionalPart = pointIndex >= 0 ? input.substring(pointIndex + 1) : null;
		
    input = pointIndex >= 0 ? input.substring(0, pointIndex) : input;
		
    String result = processor.getName(input);
		
    if (result.isEmpty())  {
		
        result = ZERO_TOKEN;
			
    
		} else if (isNegative)  {
		
        result = MINUS + SEPARATOR + result;
			
    
		}
    if (fractionalPart != null && !fractionalPart.isEmpty())  {
		
        String allZeroFraction = String.format("%0" + fractionalPart.length() + "d", 0);
			
        if (fractionalPart.equals(allZeroFraction))  {
			
            result += SEPARATOR + UNION_AND + SEPARATOR + "zero" + SEPARATOR + SCALE.getName(-fractionalPart.length());
				
        
			} else  {
			
            result += SEPARATOR + UNION_AND + SEPARATOR + processor.getName(fractionalPart) + SEPARATOR + SCALE.getName(-fractionalPart.length());
				
        
			}
    
		}
    return result;
		

	}


}