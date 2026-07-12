public class GPTCloneBench  {

 public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
        int dotPos = -1;
		
        for(int i=0;
		i<dest.length();
		i++) {
		
            if(dest.charAt(i) == '.' || dest.charAt(i) == ',') {
			
                dotPos = i;
				
                break;
				
            
			}
        
		}
        if(dotPos >= 0) {
		
            if(source.equals(".") || source.equals(",")) {
			
                return "";
				
            
			}
            if(dend <= dotPos) {
			
                return null;
				
            
			}
            if(dest.length()-dotPos > decimalDigits) {
			
                return "";
				
            
			}
        
		}
        return null;
		

	}


}