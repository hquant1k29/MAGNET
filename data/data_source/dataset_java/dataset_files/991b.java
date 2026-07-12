public class GPTCloneBench  {

 public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {
	
        int locDot = -1;
		
        int destLength = dest.length();
		
        for(int i=0;
		i<destLength;
		i++) {
		
            char character = dest.charAt(i);
			
            if(character == '.' || character == ',') {
			
                locDot = i;
				
                break;
				
            
			}
        
		}
        if(locDot >= 0) {
		
            if(source.equals(".") || source.equals(",")) {
			
                return "";
				
            
			}
            if(dend <= locDot) {
			
                return null;
				
            
			}
            if(destLength - locDot > decimalDigits) {
			
                return "";
				
            
			}
        
		}
        return null;
		

	}


}