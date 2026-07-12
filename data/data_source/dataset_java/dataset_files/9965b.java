public class GPTCloneBench  {

public String getName(String string) {
	
            String partA, partB;
		
            if(string.length()<getThreshold()) {
		
            partA = "";
			
            partB = string;
			
            
		}else {
		
            int j = string.length()-getThreshold();
			
            partA = string.substring(0, j);
			
            partB = string.substring(j);
			
            
		}
            return mergeNames(partA, partB);
		

	}


}