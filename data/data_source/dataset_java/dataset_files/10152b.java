public class GPTCloneBench  {

 private static float getRandomNumberBetween (float lowerNum, float higherNum) throws Exception  {
	
    if (lowerNum == higherNum)  {
		
        throw new Exception ("Both the numbers can not be equal");
			
    
		}
    float multiplier = (float)(Math.random() * (higherNum - lowerNum) + 1);
		
    return lowerNum + multiplier;
		

	}


}