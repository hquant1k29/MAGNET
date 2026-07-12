public class GPTCloneBench  {

 public String getName(String value) {
	
    boolean negative = false;
		
    if(value.startsWith("-")) {
		
        negative = true;
			
        value = value.substring(1);
			
    
		}
    String[] a = value.split("\\.");
		
    String name = processor.getName(a[0]);
		
    name = name.isEmpty() ? ZERO_TOKEN : negative ? MINUS.concat(SEPARATOR).concat(name) : name ;
		
    if(a.length>1) {
		
        String decimalValue = a[1];
			
        name = name.concat(SEPARATOR).concat(UNION_AND).concat(SEPARATOR).concat(decimalValue.equals("0") ? "zero" : processor.getName(decimalValue)).concat(SEPARATOR).concat(SCALE.getName(-decimalValue.length()));
			
    
		}
    return name;
		

	}


}