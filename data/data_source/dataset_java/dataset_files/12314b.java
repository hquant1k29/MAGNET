public class GPTCloneBench  {

  public static void main (String [] args)  {
	
        String test = "The quick brown fox jumped over the lazy dog.";
		
        int countA = 0, countO = 0, countSpace = 0, countDot = 0;
		
        for (int a : test.toCharArray())  {
		
            if (a == 'a' || a == 'A')  {
			
                countA++;
				
            
			} else if (a == 'o' || a == 'O')  {
			
                countO++;
				
            
			} else if (a == ' ')  {
			
                countSpace++;
				
            
			} else if (a == '.')  {
			
                countDot++;
				
            
			}
        
		}
        System.out.printf ("%s%d%n%s%d%n%s%d%n%s%d", "A: ", countA, "O: ", countO, "Space: ", countSpace, "Dot: ", countDot);
		

	}


}