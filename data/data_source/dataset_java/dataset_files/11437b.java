public class GPTCloneBench  {

 private static float getRandomNumberBetween(float numberOne, float numberTwo) throws Exception  {
	
    if (numberOne == numberTwo)  {
		
        throw new Exception ("Both the numbers can not be equal");
			
    
		}
    Random r = new Random();
		
    float random = numberOne + r.nextFloat() * (numberTwo - numberOne);
		
    return random;
		

	}


}