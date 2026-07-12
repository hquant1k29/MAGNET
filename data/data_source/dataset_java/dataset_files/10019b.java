public class GPTCloneBench  {

public String getName (String value)  {
	
    StringBuilder builder = new StringBuilder();
		
    String hi = "", lo = value;
		
    if (value.length() >= getPartDivider())  {
		
        int idx = value.length() - getPartDivider();
			
        hi = getHighProcessor().getName(value.substring(0, idx));
			
        lo = getLowProcessor().getName(value.substring(idx));
			
    
		}
    if (!hi.isEmpty())  {
		
        builder.append(hi).append(SEPARATOR).append(getToken());
			
    
		}
    if (!lo.isEmpty())  {
		
        builder.append(lo);
			
    
		}
    return builder.toString();
		

	}


}