public class GPTCloneBench  {

public static boolean isAnagram(String first, String second)  {
	
        if(first == null || second == null)
            return false;
		        first = first.replaceAll("\\s+","").toLowerCase();
		
        second = second.replaceAll("\\s+","").toLowerCase();
		        if(first.length() != second.length())
            return false;
		        int[] counter = new int[26];
		
        for(int i=0;
		i<first.length();
		i++) {
		
            counter[first.charAt(i)-97]++;
			
            counter[second.charAt(i)-97]--;
			
        
		}        for(int i:counter) {
		
            if(i!=0)
            return false;
			
        
		}        return true;
		

	}


}