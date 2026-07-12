public class GPTCloneBench  {

 
public boolean isAnagram (String s1, String s2)  {
	
    return Arrays.equals(
        s1.chars().sorted().toArray(),
        s2.chars().sorted().toArray()
    );
		

	}


}