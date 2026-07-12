public class GPTCloneBench  {

 static String transpose (String s, int rows, int columns)  {
	
    if (rows * columns != s.length()) 
        throw new IllegalArgumentException("Number of rows and columns do not equal the length of input string");
		
    StringBuilder transposedStr = new StringBuilder();
		
    int length = s.length();
		
    for (int i = 0;
		 length > 0 && i < s.length() - 1;
		 i++)  {
		
        int index = (rows * columns) % (length - 1);
			
        transposedStr.append(s.charAt(index));
			
        columns--;
			
        rows--;
			
    
		}
    transposedStr.append(s.charAt(s.length() - 1));
		
    return transposedStr.toString();
		

	}


}