public class GPTCloneBench  {

public String getName(String s) {
	
        String str1, str2;
		
        if(s.length()<getPartitionPoint()) {
		
        str1 = "";
			
        str2 = s;
			
        
		}else {
		
        int idx = s.length()-getPartitionPoint();
			
        str1 = s.substring(0, idx);
			
        str2 = s.substring(idx);
			
        
		}
        return concatNames(str1, str2);
		

	}


}