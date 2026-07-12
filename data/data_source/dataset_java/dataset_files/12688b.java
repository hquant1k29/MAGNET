public class GPTCloneBench  {

 public String getName(String value) {
	
    Boolean negativeFlag = value.startsWith("-");
		
    value = value.replace("-", "");
		
    int index = value.contains(".") ? value.indexOf("."): -1;
		
    String decimalPortion = index != -1? value.substring(index + 1): "";
		
    String integerPortion = index != -1? value.substring(0, index): value;
		
    String name = StringUtils.isNotBlank(processor.getName(integerPortion))? processor.getName(integerPortion): ZERO_TOKEN;
		
    name = negativeFlag? MINUS + SEPARATOR + name: name;
		
    if(decimalPortion.matches("0+")) {
		
        name += SEPARATOR + UNION_AND + SEPARATOR + "zero" + SEPARATOR + SCALE.getName(-decimalPortion.length());
			
    
		} else  {
		
        name += SEPARATOR + UNION_AND + SEPARATOR + processor.getName(decimalPortion) + SEPARATOR + SCALE.getName(-decimalPortion.length());
			
    
		}
    return name;
		

	}


}