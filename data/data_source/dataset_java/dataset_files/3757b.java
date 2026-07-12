public class GPTCloneBench  {

 public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {
	
        int position = -1;
		
        int destinationLength = dest.length();
		
        for(int i=0;
		i<destinationLength;
		i++) {
		
            char character = dest.charAt(i);
			
            if(character == '.' || character == ',') {
			
                position = i;
				
                break;
				
            
			}
        
		}
        if(position >= 0) {
		
            if(source.equals(".") || source.equals(",")) {
			
                return "";
				
            
			}
            if(dend <= position) {
			
                return null;
				
            
			}
            if(destinationLength - position > decimalDigits) {
			
                return "";
				
            
			}
        
		}
        return null;
		

	}


}