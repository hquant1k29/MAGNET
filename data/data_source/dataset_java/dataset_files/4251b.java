public class GPTCloneBench  {

private static float getRandomNumberBetween (float number1, float number2) throws Exception  {
	
    if (number1 == number2)  {
		
        throw new Exception ("Both the numbers can not be equal");
			
    
		}
    float randomNum = (float) Math.random ();
		
    float maxRange = Math.max (number1, number2);
		
    float minRange = Math.min (number1, number2);
		
    float minRand = (float) Math.floor (randomNum - 1);
		
    float maxRand = (float) Math.ceil (randomNum + 1);
		
    float generatedRandomNumber = (maxRange - minRange) * ( (randomNum - minRand) / (maxRand - minRand)) + minRange;
		
    return generatedRandomNumber;
		

	}


}