public class GPTCloneBench  {

 public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {
	
        int dotPosition = -1;
		
        int lengthDestination = dest.length();
		
        for(int i=0;
		i<lengthDestination;
		i++) {
		
            char aChar = dest.charAt(i);
			
            if(aChar == '.' || aChar == ',') {
			
                dotPosition = i;
				
                break;
				
            
			}
        
		}
        if(dotPosition >= 0) {
		
            if(source.equals(".") || source.equals(",")) {
			
                return "";
				
            
			}
            if(dend <= dotPosition) {
			
                return null;
				
            
			}
            if(lengthDestination - dotPosition > decimalDigits) {
			
                return "";
				
            
			}
        
		}
        return null;
		

	}


}