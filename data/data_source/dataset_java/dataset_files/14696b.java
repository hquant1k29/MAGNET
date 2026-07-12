public class GPTCloneBench  {

public String getName(String value)  {
	
    int decimalIndex = value.indexOf('.');
		
    String decimal = decimalIndex != -1 ? value.substring(decimalIndex + 1) : "";
		
    String name = processor.getName(value.replaceAll("-", "").split("\\.")[0]);
		
    return (value.charAt(0) == '-' ? MINUS.concat(SEPARATOR) : "") + name + (!decimal.isEmpty() ? SEPARATOR + processor.getName(decimal) : "");
		

	}


}