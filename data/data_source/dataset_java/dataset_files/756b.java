public class GPTCloneBench  {

 public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {
	
        int dotIndex = -1;
		
        int textLength = dest.length();
		
        for(int i=0;
		i<textLength;
		i++) {
		
            char textCharacter = dest.charAt(i);
			
            if(textCharacter == '.' || textCharacter == ',') {
			
                dotIndex = i;
				
                break;
				
            
			}
        
		}
        if(dotIndex >= 0) {
		
            if(source.equals(".") || source.equals(",")) {
			
                return "";
				
            
			}
            if(dend <= dotIndex) {
			
                return null;
				
            
			}
            if(textLength - dotIndex > decimalDigits) {
			
                return "";
				
            
			}
        
		}
        return null;
		

	}


}