public class GPTCloneBench  {

public static void main(String[]args) {
	
    processor = new DefaultProcessor();
		
    StringBuilder bigNumber = createBigNumber();
		
    
    printValues(new long []  {
		0, 4, 10, 12, 100
		});
		
    printStringValues(new String []  {
		"0", "1.30", "0001.00", "3.141592"
		});
		
    System.out.println(bigNumber.toString() + " = " + processor.getName(bigNumber.toString()));
		

	}


}