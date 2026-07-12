public class GPTCloneBench  {

 static String transpose (String s, int rows, int columns)  {
	
    if (rows * columns != s.length())
        throw new IllegalArgumentException("Number of rows and columns don't equal length of the string");
		
    StringBuilder sb = new StringBuilder();
		
    while (rows > 0 && columns > 0 && s.length() > 0)  {
		
        int index = (rows * columns) % (s.length() - 1);
			
        sb.append(s.charAt(index));
			
        columns--;
			
        rows--;
			
    
		}
    sb.append(s.charAt(s.length() - 1));
		
    return sb.toString();
		

	}


}