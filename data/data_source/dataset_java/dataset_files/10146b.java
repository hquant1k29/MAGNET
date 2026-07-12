public class GPTCloneBench  {

 private static float getRandomNumberBetween (float min, float max) throws Exception  {
	
    if (min == max)  {
		
        throw new Exception ("Both numbers can not be equal");
			
    
		}
    float delta = max - min;
		
    float randomNumberInRange = (float) (Math.random() * delta) + min;
		
    return randomNumberInRange;
		

	}


}