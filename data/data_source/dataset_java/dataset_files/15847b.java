public class GPTCloneBench  {

public boolean isAnagram(String s1, String s2)  {
	
    return Collections.frequency(Arrays.asList(s1.split("")), null) == 
           Collections.frequency(Arrays.asList(s2.split("")), null);
		

	}


}