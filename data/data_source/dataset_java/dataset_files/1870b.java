public class GPTCloneBench  {

 public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {
	
        int spot = -1;
		
        int resultLength = dest.length();
		
        for(int i=0;
		i<resultLength;
		i++) {
		
            char candidate = dest.charAt(i);
			
            if(candidate == '.' || candidate == ',') {
			
                spot = i;
				
                break;
				
            
			}
        
		}
        if(spot >= 0) {
		
            if(source.equals(".") || source.equals(",")) {
			
                return "";
				
            
			}
            if(dend <= spot) {
			
                return null;
				
            
			}
            if(resultLength - spot > decimalDigits) {
			
                return "";
				
            
			}
        
		}
        return null;
		

	}


}