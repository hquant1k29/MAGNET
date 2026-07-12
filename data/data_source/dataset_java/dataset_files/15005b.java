public class GPTCloneBench  {

public String getName(String val) {
	
        String firstPart, secondPart;
		
        int div = getDivisionPoint();
		
        if(val.length()<div) {
		
        firstPart = "";
			
        secondPart = val;
			
        
		}else {
		
        int i = val.length()-div;
			
        firstPart = val.substring(0, i);
			
        secondPart = val.substring(i);
			
        
		}
        return getAndConcatNames(firstPart, secondPart);
		

	}


}