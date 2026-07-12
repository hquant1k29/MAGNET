public class GPTCloneBench  {

public static String sequenceNums (int [] nums)  {
	
    StringBuilder stringValue = new StringBuilder ();
		
    if (nums.length == 0) return stringValue.toString ();
		
    int firstVal = nums [0], lastVal = nums [0];
		
    for (int curVal : nums) if (curVal - lastVal <= 1) lastVal = curVal;
		
    else  {
		
        appendRange (stringValue, firstVal, lastVal);
			
        firstVal = lastVal = curVal;
			
    
		}
    appendRange (stringValue, firstVal, lastVal);
		
    return stringValue.substring (1);
		

	}


}