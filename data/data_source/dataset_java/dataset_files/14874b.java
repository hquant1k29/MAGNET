public class GPTCloneBench  {

 private static float getRandomNumberBetween (float numberOne, float numberTwo) throws Exception  {
	
    if (numberOne >= numberTwo)  {
		
        throw new Exception ("Number 1 must be a lower value than number 2");
			
    
		}
    float diff = numberTwo - numberOne;
		
    return (float) (Math.random() * diff + numberOne);
		

	}


}