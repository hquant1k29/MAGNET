public class GPTCloneBench  {

 private static float getRandomNumberBetween(float numberOne, float numberTwo) throws Exception  {
	
    if (numberOne == numberTwo)  {
		
        throw new Exception ("Both numbers can not be equal");
			
    
		}
    float diff = Math.abs(numberTwo - numberOne);
		
    return (float) ((Math.random() * diff) + Math.min(numberOne, numberTwo));
		

	}


}