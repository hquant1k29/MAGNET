public class GPTCloneBench  {

 private static float getRandomNumberBetween(float numberOne, float numberTwo) throws Exception  {
	
    if (numberOne == numberTwo)  {
		
        throw new Exception ("Both the numbers cannot be equal");
			
    
		}
    float random = new Random().nextFloat();
		
    return numberOne + (random * (numberTwo - numberOne));
		

	}


}