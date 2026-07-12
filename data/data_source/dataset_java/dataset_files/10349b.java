public class GPTCloneBench  {

 private static float getRandomNumberBetween(float numberOne, float numberTwo) throws Exception  {
	
    if (numberOne == numberTwo)  {
		
        throw new Exception ("Both the numbers can not be equal");
			
    
		}
    return new Random().nextFloat() * (numberTwo - numberOne) + numberOne;
		

	}


}