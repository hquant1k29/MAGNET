public class GPTCloneBench  {

public static void main(String[]args) {
	
    processor = new DefaultProcessor();
		
    StringBuilder bigNumber = new StringBuilder();
		
    long[] values = {
		0, 4, 10, 12, 100, 108, 299
		};
    String[] strValues = {
		 "0", "1.30", "0001.00", "3.141592"
		};
    printValues(values);
		
    printStringValues(strValues);
		
    printBigNumber(bigNumber);
		

	}


}