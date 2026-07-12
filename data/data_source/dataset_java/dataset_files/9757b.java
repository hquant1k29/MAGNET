public class GPTCloneBench  {

private static float getRandomNumberBetween (float numberOne, float numberTwo) throws Exception  {
	
    if (numberOne == numberTwo)  {
		
        throw new Exception ("Both the numbers can not be equal");
			
    
		}
    float rand = (float)(Math.random () * (numberTwo - numberOne) + numberOne);
		
    return rand;
		

	}


}