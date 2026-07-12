public class GPTCloneBench  {

 private static float getRandomNumberBetween (float minimum, float maximum) throws Exception  {
	
    if(minimum == maximum)
        throw new Exception("Both numbers can not be equal");
		
    float range = maximum - minimum;
		
    return (float)((Math.random() * range) + minimum);
		

	}


}