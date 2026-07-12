public class GPTCloneBench  {

 static String transpose (String s, int rows, int columns)  {
	
    if (rows * columns != s.length())  {
		
        throw new IllegalArgumentException("Amount of rows and columns doesn't match the length of the String");
			
    
		}
    StringBuilder sb = new StringBuilder();
		
    for (int i = 0 ;
		 i < s.length() - 1 ;
		 i++)  {
		
        int characterIndex = i * columns % (s.length() - 1);
			
        sb.append(s.charAt(characterIndex));
			
    
		}
    sb.append(s.charAt(s.length() - 1));
		
    return sb.toString();
		

	}


}