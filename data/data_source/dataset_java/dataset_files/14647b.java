public class GPTCloneBench  {

public String getName(String value)  {
	
    boolean isNegative = value.charAt(0) == '-';
		
    if (isNegative) value = value.substring (1);
		
    int indexOfDecimal = value.indexOf(".");
		
    String decimalValue = indexOfDecimal >= 0 ? value.substring(indexOfDecimal + 1) : null;
		
    String mainName = "".equals(processor.getName(value.substring (0, indexOfDecimal))) ? ZERO_TOKEN : processor.getName(value.substring (0, indexOfDecimal));
		
    mainName = isNegative ? MINUS.concat(SEPARATOR).concat(mainName) : mainName;
		
    if (decimalValue != null && !decimalValue.isEmpty())  {
		
        String allZeroDecimal = "".padStart(decimalValue.length(), '0');
			
        mainName += SEPARATOR.concat(UNION_AND).concat(SEPARATOR).concat(decimalValue.equals(allZeroDecimal) ? "zero" + SEPARATOR + SCALE.getName(- decimalValue.length()) : processor.getName(decimalValue) + SEPARATOR + SCALE.getName(-decimalValue.length()));
			
    
		}
    return mainName;
		

	}


}