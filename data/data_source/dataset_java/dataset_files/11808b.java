public class GPTCloneBench  {

public String getNameFromValue (String value)  {
	
    boolean negative = value.startsWith ("-");
		
    value = negative ? value.substring (1) : value;
		
    int decimals = value.indexOf (".");
		
    String decimalValue = decimals != -1 ? value.substring (decimals + 1) : null;
		
    value = decimals != -1 ? value.substring (0, decimals) : value;
		
    String name = callProcessor (value);
		
    return buildName(negative, name, decimalValue);
		

	}


}