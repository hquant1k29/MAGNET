public class GPTCloneBench  {

 public String getName(String value) {
	
    NumberFormat nf = NumberFormat.getInstance();
		
    Number number = nf.parse(value);
		
    String name = processor.getName(number.intValue());
		
    if(number.doubleValue() < 0)
        name = MINUS.concat(SEPARATOR).concat(name);
		
    if(number.doubleValue() != number.intValue()) {
		
        String decimal = processor.getName(number.doubleValue() - number.intValue());
			
        name += SEPARATOR + UNION_AND + SEPARATOR + decimal + SEPARATOR + SCALE.getName(-decimal.length());
			
    
		}
    return name;
		

	}


}