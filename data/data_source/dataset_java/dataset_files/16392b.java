public class GPTCloneBench  {

 public String getName(String value) {
	
    String high = "", low = value;
		
    if (value.length() >= getPartDivider()) {
		
        int index = value.length() - getPartDivider();
			
        high = value.substring(0, index);
			
        low = value.substring(index);
			
    
		}    StringJoiner sj = new StringJoiner(SEPARATOR);
		
    sj.add(getHighProcessor().getName(high));
		
    sj.add(getToken());
		
    sj.add(getLowProcessor().getName(low));
		    return sj.toString();
		

	}


}