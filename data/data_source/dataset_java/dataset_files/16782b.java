public class GPTCloneBench  {

public String getName(String str) {
	
        String high, low;
		
        if(str.length()<getDivider()) {
		
        high = "";
			
        low = str;
			
        
		}else {
		
        int pos = str.length()-getDivider();
			
        high = str.substring(0, pos);
			
        low = str.substring(pos);
			
        
		}
        return getNameFromParts(high, low);
		

	}


}