public class GPTCloneBench  {

public String getName(String value)  {
	
    boolean neg = value.startsWith("-");
		
    if (neg) value = value.substring(1);
		
    int dec = value.indexOf(".");
		
    String decVal = dec >= 0 ? value.substring(dec + 1) : null;
		
    value = dec >= 0 ? value.substring(0, dec) : value;
		
    String name = "".equals(processor.getName(value))? ZERO_TOKEN : processor.getName(value);
		
    if(neg) name = MINUS + SEPARATOR + name;
		
    if (decVal != null && !decVal.isEmpty())  {
		
        String zeroDecVal = new String(new char[decVal.length()]).replace('\0', '0');
			
        name += decVal.equals(zeroDecVal) ? SEPARATOR + UNION_AND + SEPARATOR + "zero" + SEPARATOR + SCALE.getName(- decVal.length()) : SEPARATOR + UNION_AND + SEPARATOR + processor.getName(decVal) + SEPARATOR + SCALE.getName(- decVal.length());
			
    
		}
    return name;
		

	}


}