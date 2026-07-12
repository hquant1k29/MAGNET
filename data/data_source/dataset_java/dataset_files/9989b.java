public class GPTCloneBench  {

public String getName(String value)  {
	
    boolean negative = value.startsWith("-");
		
    String formatter = negative ? "%s%s%s" : "%s";
		
    int i = value.indexOf(".");
		
    return String.format(formatter,
            negative ? MINUS.concat(SEPARATOR) : "",
            processor.getName(value.substring(negative ? 1 : 0, i != -1 ? i : value.length())),
            i != -1 ? SEPARATOR.concat(processor.getName(value.substring(i + 1))) : "");
		

	}


}