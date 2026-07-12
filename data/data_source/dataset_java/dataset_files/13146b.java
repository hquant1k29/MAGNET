public class GPTCloneBench  {

 static String transpose (String s, int rows, int columns)  {
	
    if (rows * columns != s.length())
        throw new IllegalArgumentException("Number of rows and columns do not equal the length of input string");
		
    StringBuilder transposedStr = new StringBuilder();
		
    int length = s.length();
		
    int i = 0;
		
    while (length > 0)  {
		
        int index = (i * columns) % (length - 1);
			
        transposedStr.append(s.charAt(index));
			
        i++;
			
        length--;
			
    
		}
    transposedStr.append(s.charAt(s.length() - 1));
		
    return transposedStr.toString();
		

	}


}