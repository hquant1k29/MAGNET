public class GPTCloneBench  {

 private static float getRandomNumberBetween (float firstNumber, float secondNumber) throws Exception  {
	
    if (firstNumber == secondNumber)  {
		
        throw new Exception ("Both the numbers can not be equal");
			
    
		}
    float randomNumBetween = 0;
		
    float lowerRange = Math.min(firstNumber, secondNumber);
		
    float upperRange = Math.max(firstNumber, secondNumber);
		
    double normalizedDouble = Math.random() *(upperRange - lowerRange) + lowerRange;
		
    randomNumBetween = (float)normalizedDouble;
		
    return randomNumBetween;
		

	}


}