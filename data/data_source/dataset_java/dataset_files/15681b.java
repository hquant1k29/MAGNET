public class GPTCloneBench  {

public String getName(String value)  {
	
    int decimalIndex = value.indexOf(".");
		
    value = value.replace(".","");
		
    String name = processor.getName(value.substring(decimalIndex < 0 ? 0 : decimalIndex));
		
    return decimalIndex < 0 && value.startsWith("-") ? MINUS.concat(SEPARATOR).concat(name) : name;
		

	}


}