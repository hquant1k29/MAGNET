public class GPTCloneBench  {

 public static boolean isAnagram (String first, String second)  {
	 
	  String positive = first.toLowerCase();
		 
	  String negative = second.toLowerCase();
		 
	  if (positive.length() != negative.length())  {
		 
	    return false;
			 
	  
		} 
	  int[] checksum = new int[26];
		 
	  for (int i = 0;
		 i < positive.length();
		 i++)  {
		 
	    int pos = positive.charAt(i) - 97;
			 
	    checksum[pos]++;
			 
	    int neg = negative.charAt(i) - 97;
			 
	    checksum[neg]--;
			 
	  
		} 
	  int diff = 0;
		 
	  for (int val : checksum)  {
		 
	    diff += val;
			 
	  
		} 
	  return diff == 0;
		 

	}


}