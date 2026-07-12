public class GPTCloneBench  {

 static String transpose (String s, int rows, int columns)  {
	
    if (rows * columns != s.length()) throw new IllegalArgumentException("Number of rows and columns not equal to length of the input string");
		
    StringBuilder transposedStr = new StringBuilder();
		
    for (int i = 0;
		 i < s.length() - 1;
		 i++)  {
		
        int rowIndex = (i * columns) % (s.length() - 1);
			
        transposedStr.append(s.charAt(rowIndex));
			
    
		}
    transposedStr.append(s.charAt(s.length() - 1));
		
    return transposedStr.toString();
		

	}


}