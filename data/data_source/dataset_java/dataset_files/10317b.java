public class GPTCloneBench  {

 static String transpose (String s, int rows, int columns)  {
	
    if (rows * columns != s.length()) throw new IllegalArgumentException("Number of rows and columns do not equate to the length of the String.");
		
    StringBuilder sb = new StringBuilder();
		
    int index = 0;
		
    while (sb.length() < s.length() - 1)  {
		
        index = (index * columns) % (s.length() - 1);
			
        sb.append(s.charAt(index));
			
        index += 1;
			
    
		}
    sb.append(s.charAt(s.length() - 1));
		
    return sb.toString();
		

	}


}