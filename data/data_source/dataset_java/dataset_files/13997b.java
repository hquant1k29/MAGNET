public class GPTCloneBench  {

public static void main (String [] args)  {
	
	String string = "aaabbbbbaccc";
				
	String result = "";
					
	char currentChar;
			
	int counter = 1;
		
	
	for (int i = 0;
		 i < string.length();
		 i++)  {
		
		currentChar = string.charAt(i);
			
		if (i + 1 < string.length())  {
			
			if (currentChar == string.charAt(i+1))  {
				
				counter++;
					
			
				}
			else  {
				
				result += (currentChar + "" + counter);
					
				counter = 1;
					
			
				}
		
			}
		else  {
			
			result += (currentChar + "" + counter);
					
		
			}
	
		}
	
	System.out.println("result is = " + result);
		

	}


}