public class GPTCloneBench  {

public static boolean isAnagram(String s1, String s2) {
	
    if(s1.length()!=s2.length())
      return false;
		
    s1=s1.toLowerCase();
		
    s2=s2.toLowerCase();
		
    int[] array=new int[26];
		   
    for(int i=0;
		i<s1.length();
		i++)
        array[s1.charAt(i)-97]++;
		   
    for(int i=0;
		i<s2.length();
		i++)
        if(--array[s2.charAt(i)-97]<0)
           return false;
		
    return true;
		

	}


}