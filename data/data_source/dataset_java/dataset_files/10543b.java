public class GPTCloneBench  {

 public String getName(String value) {
	
    String negativeSign = value.startsWith("-") ? MINUS.concat(SEPARATOR) : "";
		
    value = value.replace("-", "");
		
    int dotIndex = value.indexOf(".");
		
    String integerValue = dotIndex >= 0 ? value.substring(0, dotIndex) : value;
		
    String decimalValue = dotIndex >= 0 ? value.substring(dotIndex+1) : null;
		
    String name = processor.getName(integerValue);
		
    if(negativeSign.length() > 0 || !name.isEmpty())  {
		
        if (name.isEmpty()) {
			
            name = ZERO_TOKEN;
				
        
			}
        name = negativeSign.concat(name);
			
    
		}
    if(decimalValue != null && !decimalValue.isEmpty()) {
		
        if(decimalValue.equals("0")) {
			
            name = name.concat(SEPARATOR).concat(UNION_AND).concat(SEPARATOR).concat("zero").concat(SEPARATOR).concat(SCALE.getName(-decimalValue.length()));
				
        
			}else {
			
            name = name.concat(SEPARATOR).concat(UNION_AND).concat(SEPARATOR).concat(processor.getName(decimalValue)).concat(SEPARATOR).concat(SCALE.getName(-decimalValue.length()));
				
        
			}
    
		}
    return name;
		

	}


}