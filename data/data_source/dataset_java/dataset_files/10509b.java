public class GPTCloneBench  {

public String getName(String inputString)  {
	
    boolean signNegative = inputString.startsWith("-");
		
    if (signNegative)  {
		
        inputString = inputString.substring(1);
			
    
		}
    int decimalPointIndex = inputString.indexOf(".");
		
    String fractionalValue = decimalPointIndex >= 0 ? inputString.substring(decimalPointIndex + 1) : null;
		
    inputString = decimalPointIndex >= 0 ? inputString.substring(0, decimalPointIndex) : inputString;
		
    String result = processor.getName(inputString).isEmpty() ? ZERO_TOKEN : processor.getName(inputString);
		
    result = signNegative ? MINUS + SEPARATOR + result : result;
		
    if (fractionalValue != null && !fractionalValue.isEmpty())  {
		
        String allZeroFractionalValue = String.format("%0" + fractionalValue.length() + "d", 0);
			
        result += fractionalValue.equals(allZeroFractionalValue) 
            ? SEPARATOR + UNION_AND + SEPARATOR + "zero" + SEPARATOR + SCALE.getName(-fractionalValue.length()) 
            : SEPARATOR + UNION_AND + SEPARATOR + processor.getName(fractionalValue) + SEPARATOR + SCALE.getName(-fractionalValue.length());
			
    
		}
    return result;
		

	}


}