public class GPTCloneBench  {

public static String shuffleType4 (String theInput)  {
	
    char [] eachChar = theInput.toCharArray ();
		
    for (int j = 0;
		
    j < eachChar.length;
		 j ++)  {
		
        int ranNumber = (int) (Math.random () * eachChar.length);
			
        char aTempChar = eachChar [j];
			
        eachChar [j] = eachChar [ranNumber];
			
        eachChar [ranNumber] = aTempChar;
			
    
		}
    return new String (eachChar);
		

	}


}