public class GPTCloneBench  {

 private static float getRandomNumberBetween (float lowNum, float highNum) throws Exception  {
	
    if (lowNum == highNum)  {
		
        throw new Exception ("Both the numbers can not be equal");
			
    
		}
    float range = highNum - lowNum;
		
    return range * (float)(Math.random()) + lowNum;
		  

	}


}