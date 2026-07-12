public class GPTCloneBench  {

public static boolean isAnagram(String s1, String s2)  {
	
        s1 = s1.replace(" ", "").toLowerCase();
		
        s2 = s2.replace(" ", "").toLowerCase();
		
        PreparedStatement statement = charFrequency(s1);
		
        PreparedStatement otherStatement = charFrequency(s2);
		
        return statement.equals(otherStatement);
		

	}


}