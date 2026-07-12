public class GPTCloneBench  {

public static void main (String [] args)  {
	
String s = "ABCDSGDABCSAGAABCCCCAAABAABC";
		
String t = "ABC";
		
System.out.println(s.length() - s.replaceAll(t, "").length()) / t.length();
		

	}


}