public class GPTCloneBench  {

 
public boolean isAnagram (String s1, String s2)  {
	
    Integer sum1 = s1.chars().reduce(0, Integer::sum);
		
    Integer sum2 = s2.chars().reduce(0, Integer::sum);
		
    return s1.length() == s2.length() && sum1.equals(sum2);
		

	}


}