public class GPTCloneBench  {

public static boolean isAnagram(String str1, String str2)  {
	
   str1 = str1.toLowerCase();
		
   str2 = str2.toLowerCase();
		
   str1 = str1.replaceAll("\\s", "");
		 
   str2 = str2.replaceAll("\\s", "");
		
   char[] c1 = str1.toCharArray();
		
   char[] c2 = str2.toCharArray();
		
   Arrays.sort(c1);
		
   Arrays.sort(c2);
		
   String sc1 = new String(c1);
		
   String sc2 = new String(c2);
		
   return sc1.equals(sc2);
		

	}


}