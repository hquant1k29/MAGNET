public class GPTCloneBench  {

 static String transpose (String s, int rows, int columns)  {
	
    if (rows * columns != s.length())  {
		
        throw new IllegalArgumentException("Number of rows and columns doesn't equal length of input string");
			
    
		}
    StringBuilder sb = new StringBuilder();
		
    int i = 0;
		
    while (i < (s.length() - 1))  {
		
        sb.append(s.charAt(i * columns % (s.length() - 1)));
			
        i++;
			
    
		}
    sb.append(s.charAt(s.length() - 1));
		
    return sb.toString();
		

	}


}