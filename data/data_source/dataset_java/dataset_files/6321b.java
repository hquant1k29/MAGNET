public class GPTCloneBench  {

public String getName (String input)  {
	
boolean negative = false;
		
    if (input.startsWith ("-"))  {
		
        negative = true;
			
        input = input.substring (1);
			
    
		}
    int point = input.indexOf (".");
		
    String decimalPoint = null;
		
    if (point >= 0)  {
		
        decimalPoint = input.substring (point + 1);
			
        input = input.substring (0, point);
			
    
		}
    String name = ("".equals(processor.getName(input))) ? ZERO_TOKEN : processor.getName(input);
		
    if (negative)  {
		
        name = MINUS + SEPARATOR.concat(name);
			
    
		}
    if (decimalPoint != null && !decimalPoint.isEmpty())  {
		
        String nullDecimalPoint = new String(new char[decimalPoint.length ()]).replace("\0", "0");
			
        if (decimalPoint.equals(nullDecimalPoint))  {
			
            name = name.concat(SEPARATOR).concat(UNION_AND).concat(SEPARATOR).concat("zero").concat(SEPARATOR).concat(SCALE.getName(-decimalPoint.length()));
				
        
			} else  {
			
            name = name.concat(SEPARATOR).concat(UNION_AND).concat(SEPARATOR).concat(processor.getName(decimalPoint)).concat(SEPARATOR).concat(SCALE.getName(-decimalPoint.length()));
				
        
			}
    
		}
    return name;
		

	}


}