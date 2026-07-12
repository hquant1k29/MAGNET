public class GPTCloneBench  {

public String getName(String value) {
	
        String first, second;
		
        if (value.length()<getDivider()) {
		
        first = "";
			
        second = value;
			
        
		}
        else {
		
        int point = value.length()-getDivider();
			
        first = value.substring(0, point);
			
        second = value.substring(point);
			
        
		}
        String firstName = getHighProcessor().getName(first);
		
        String secondName = getLowProcessor().getName(second);
		
        return appendName(firstName, secondName);
		

	}


}