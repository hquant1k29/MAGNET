public class GPTCloneBench  {

public String getName (String data)  {
	
    boolean is_negative = data.startsWith ("-");
		
    if (is_negative)  {
		
        data = data.substring (1);
			
    
		}
    int decimal_point = data.indexOf (".");
		
    String decimal_value = decimal_point >= 0 ? data.substring (decimal_point + 1) : null;
		
    data = decimal_point >= 0 ? data.substring (0, decimal_point) : data;
		
    String result = "".equals (processor.getName (data)) ? ZERO_TOKEN : processor.getName (data);
		
    if (is_negative)  {
		
        result = MINUS + SEPARATOR + result;
			
    
		}
    if (decimal_value != null && !"".equals (decimal_value))  {
		
        String zeroes = new String(new char [decimal_value.length()]).replace("\0", "0");
			
        if (decimal_value.equals (zeroes))  {
			
            result = result.concat(SEPARATOR).concat(UNION_AND).concat(SEPARATOR).concat("zero").concat(SEPARATOR).concat(SCALE.getName(-decimal_value.length()));
				
        
			} else  {
			
            result = result.concat(SEPARATOR).concat(UNION_AND).concat(SEPARATOR).concat(processor.getName(decimal_value)).concat(SEPARATOR).concat(SCALE.getName(-decimal_value.length()));
				
        
			}
    
		}
    return result;
		

	}


}