public class GPTCloneBench  {

 static String transpose (String s, int rows, int columns)  {
	
    if (!(rows * columns == s.length()))  {
		
        throw new IllegalArgumentException("Amount of rows and columns doesn't match the length of the String");
			
    
		}
    int n = s.length();
		
    StringBuilder sb = new StringBuilder();
		
    for (int i = 0;
		 i < n - 1;
		 i++)  {
		
        int colIndex = i * columns % (n - 1);
			
        sb.append(s.charAt(colIndex));
			
    
		}
    sb.append(s.charAt(n - 1));
		
    return sb.toString();
		

	}


}