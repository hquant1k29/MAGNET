public class GPTCloneBench  {

 public String getName(String value)  {
	
    StringBuilder sb = new StringBuilder();
		
    if(negative) sb.append(MINUS).append(SEPARATOR);
		
    sb.append(name);
		
    if(decimalValue != null)  {
		
        sb.append(SEPARATOR).append(UNION_AND).append(SEPARATOR);
			
        if(decimalValue.equals(zeroDecimalValue))  {
			
            sb.append("zero").append(SEPARATOR).append(SCALE.getName(-decimalValue.length()));
				
        
			} else  {
			
            sb.append(processor.getName(decimalValue)).append(SEPARATOR).append(SCALE.getName(-decimalValue.length()));
				
        
			}
    
		}
    return sb.toString();
		

	}


}