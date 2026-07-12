public class GPTCloneBench  {

 public String getName(String value) {
	
    BigDecimal bValue = new BigDecimal(value);
		
    BigInteger iValue = bValue.toBigInteger();
		
    String name = processor.getName(iValue.toString());
		
    if(bValue.signum() == -1) {
		
        name = MINUS.concat(SEPARATOR).concat(name);
			
    
		}
    BigDecimal fraction = bValue.remainder(BigDecimal.ONE);
		
    if(fraction.compareTo(BigDecimal.ZERO) != 0) {
		
        String fractName = processor.getName(value.substring(value.indexOf(".") + 1));
			
        name = name.concat(SEPARATOR).concat(UNION_AND).concat(SEPARATOR).concat(fractName).concat(SEPARATOR).concat(SCALE.getName(-fractName.length()));
			
    
		}
    return name;
		

	}


}