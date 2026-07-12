public class GPTCloneBench  {

 private static float getRandomNumberBetween (float a, float b) throws Exception  {
	
    if (a == b)  {
		
        throw new Exception ("Both numbers can not be equal");
			
    
		}
    float difference = b - a;
		
    float randomNumberInRange = (float) (Math.random() * difference + a);
		
    return randomNumberInRange;
		

	}


}