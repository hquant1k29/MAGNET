public class GPTCloneBench  {

 private static float getRandomNumberBetween (float firstVal, float secondVal) throws Exception  {
	
    if (firstVal == secondVal)  {
		
        throw new Exception ("Both numbers can not be equal");
			
    
		}
    float diff = secondVal - firstVal;
		
    double randVal = Math.random() * diff;
		
    return (float)(randVal + firstVal);
		

	}


}