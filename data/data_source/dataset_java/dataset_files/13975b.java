public class GPTCloneBench  {

 private static float getRandomNumberBetween(float numberOne, float numberTwo) throws Exception  {
	
    if (numberOne == numberTwo)  {
		
        throw new Exception ("Both numbers can not be equal");
			
    
		}
    return (float) (Math.random() * (Math.abs(numberTwo - numberOne)) + Math.min(numberOne, numberTwo));
		

	}


}