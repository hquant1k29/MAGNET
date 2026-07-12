public class GPTCloneBench  {

private static float getRandomNumberBetween (float numberOne, float numberTwo) throws Exception  {
	
    if (numberOne == numberTwo)  {
		
        throw new Exception ("Both the numbers can not be equal");
			
    
		}
    float rand = (float) (Math.random() * (numberTwo - numberOne) + numberOne);
		
    float genRand;
		
    if (rand - (int) rand > 0.5)  {
		
        genRand = (float) (Math.ceil(rand) + numberOne);
			
    
		}
    else  {
		
        genRand = (float) (Math.floor(rand) + numberOne);
			
    
		}
    return genRand;
		

	}


}