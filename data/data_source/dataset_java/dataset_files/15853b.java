public class GPTCloneBench  {

public static void main (String [] args)  {
	
String str = "ABCDSGDABCSAGAABCCCCAAABAABC";
		
String findStr = "ABC";
		
System.out.println(str.length() - str.replace(findStr, "").length()) / findStr.length();
		

	}


}