public class GPTCloneBench  {

 public static boolean isAnagram(String s1, String s2)  {
	
        s1=s1.toLowerCase();
		
        s2=s2.toLowerCase();
		
        if(s1.length()!=s2.length()) {
		
            return false;
			
        
		}
        int[] s1Array = new int[26];
		
        int[] s2Array = new int[26];
		
        for(char c:s1.toCharArray()) {
		
            s1Array[c-'a']++;
			
        
		}
        for(char c:s2.toCharArray()) {
		
            s2Array[c-'a']++;
			
        
		}
        return Arrays.equals(s1Array,s2Array);
		

	}


}