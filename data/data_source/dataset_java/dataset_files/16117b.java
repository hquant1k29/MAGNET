public class GPTCloneBench  {

public String getName(String s) {
	
        String high, low;
		
        if(s.length()<getDivider()) {
		
        high = "";
			
        low = s;
			
        
		}else {
		
        int i = s.length()-getDivider();
			
        high = s.substring(0, i);
			
        low = s.substring(i);
			
        
		}
        return appendNames(getHighProcessor().getName(high), getLowProcessor().getName(low));
		

	}


}