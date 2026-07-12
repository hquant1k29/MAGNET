public class GPTCloneBench  {

 
public static boolean isAnagram(String s1, String s2)  {
	
    String processedS1 = s1.toLowerCase().replaceAll(" ", "");
		
    String processedS2 = s2.toLowerCase().replaceAll(" ", "");
		
    return processedS1.length() == processedS2.length() && processedS1.chars().sum() == processedS2.chars().sum();
		

	}


}