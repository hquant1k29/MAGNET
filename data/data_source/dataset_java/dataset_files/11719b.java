public class GPTCloneBench  {

 public String getName (String value)  {
	
    boolean negative = false;
		
    if (value.charAt(0) == '-')  {
		
        negative = true;
			
        value = value.substring (1);
			
    
		}
    int decimalIdx = value.indexOf (".");
		
    String decValue = (decimalIdx >= 0) ? value.substring (decimalIdx + 1) : null;
		
    value = (decimalIdx >= 0) ? value.substring (0, decimalIdx) : value;
		
    String name = processor.getName (value);
		
    name = (name.isEmpty ()) ? ZERO_TOKEN : name;
		
    name = (negative) ? MINUS + SEPARATOR + name : name;
		
    if (decValue != null && !decValue.isEmpty ())  {
		
        name += SEPARATOR + UNION_AND + SEPARATOR + processor.getName (decValue) + SEPARATOR + SCALE.getName (- decValue.length ());
			
    
		}
    return name;
		

	}


}