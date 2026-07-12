public class GPTCloneBench  {

public String getName (String value)  {
	
    String text = (value.charAt(0) == '-') ? value.substring(1) : value;
		
    int point = text.indexOf(".");
		
    String decimals = (point > -1) ? text.substring(point + 1) : null;
		
    text = (point > -1) ? text.substring(0, point) : text;
		
    String name = processor.getName(text);
		
    name = (name.isEmpty()) ? ZERO_TOKEN : ((value.charAt(0) == '-') ? MINUS.concat(SEPARATOR).concat(name) : name);
		
    if (decimals != null && !decimals.isEmpty())  {
		
        String zeroDecimals = new String(new char[decimals.length()]).replace("\0", "0");
			
        name = decimals.equals(zeroDecimals) ? name.concat(SEPARATOR).concat(UNION_AND).concat(SEPARATOR).concat("zero").concat(SEPARATOR).concat(SCALE.getName(-decimals.length())) : name.concat(SEPARATOR).concat(UNION_AND).concat(SEPARATOR).concat(processor.getName(decimals)).concat(SEPARATOR).concat(SCALE.getName(-decimals.length()));
			
    
		}
    return name;
		

	}


}