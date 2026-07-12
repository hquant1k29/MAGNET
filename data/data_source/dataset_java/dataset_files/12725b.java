public class GPTCloneBench  {

public String getName(String input)  {
	
    int decimalIndex = input.indexOf(".");
		
    String decimalValue = decimalIndex >= 0 ? input.substring(decimalIndex + 1) : "";
		
    boolean isNegative = input.startsWith("-");
		
    String name = processor.getName(isNegative ? input.substring(1, decimalIndex) : input.substring(0, decimalIndex));
		
    return String.format(isNegative ? "%s%s%s" : "%s", isNegative ? MINUS + SEPARATOR : "", name, decimalValue.isEmpty() ? "" : SEPARATOR + decimalValue);
		

	}


}