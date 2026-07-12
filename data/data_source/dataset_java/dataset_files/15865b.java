public class GPTCloneBench  {

public String getName(String value)  {
	
    boolean negativeVal = false;
		
    if (value.startsWith("-"))  {
		
        negativeVal = true;
			
        value = value.substring(1);
			
    
		}
    int decimalPlace = value.indexOf(".");
		
    String decimalValue = null;
		
    if (decimalPlace >= 0)  {
		
        decimalValue = value.substring(decimalPlace + 1);
			
        value = value.substring(0, decimalPlace);
			
    
		}
    String resultName = processor.getName(value).isEmpty() ? ZERO_TOKEN : processor.getName(value);
		
    if (negativeVal)  {
		
        resultName = MINUS + SEPARATOR + resultName;
			
    
		}
    if (decimalValue != null && !decimalValue.isEmpty())  {
		
        String allZeroDecimalValue = String.format("%0" + decimalValue.length() + "d", 0);
			
        resultName += decimalValue.equals(allZeroDecimalValue) ? SEPARATOR + UNION_AND + SEPARATOR + "zero" + SEPARATOR + SCALE.getName(-decimalValue.length()) : SEPARATOR + UNION_AND + SEPARATOR + processor.getName(decimalValue) + SEPARATOR + SCALE.getName(-decimalValue.length());
			
    
		}
    return resultName;
		

	}


}