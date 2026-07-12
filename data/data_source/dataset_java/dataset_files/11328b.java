public class GPTCloneBench  {

 public static boolean isAnagram(String first, String second)  {
	
    String f = first.replaceAll("\\s", "").toLowerCase();
		
    String s = second.replaceAll("\\s", "").toLowerCase();
		
    boolean status = true;
		
    if (f.length() != s.length())  {
		
        status = false;
			
    
		} else  {
		
        char[] ArrayS1 = f.toCharArray();
			
        char[] ArrayS2 = s.toCharArray();
			
        Arrays.sort(ArrayS1);
			
        Arrays.sort(ArrayS2);
			
        status = Arrays.equals(ArrayS1, ArrayS2);
			
    
		}
    return status;
		

	}


}