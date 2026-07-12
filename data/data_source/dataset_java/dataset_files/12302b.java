public class GPTCloneBench  {

public String getName(String inputString) {
	
        String part1, part2;
		
        if(inputString.length()<getSplitPosition()) {
		
        part1 = "";
			
        part2 = inputString;
			
        
		}else {
		
        int i = inputString.length()-getSplitPosition();
			
        part1 = inputString.substring(0, i);
			
        part2 = inputString.substring(i);
			
        
		}
        return processAndGetNames(part1, part2);
		

	}


}