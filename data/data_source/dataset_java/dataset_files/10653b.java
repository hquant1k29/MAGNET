public class GPTCloneBench  {

public static void main(String... args)  {
	
    processor = new DefaultProcessor();
		
    Arrays.stream(new long[]  {
		0,4,10,12,100,108,299,1000,1003,2040,45213,100000
		}).forEach(val ->
                    System.out.println(val + " = " + processor.getName(val)));
		
    Arrays.stream(new String[]  {
		"0", "1.30", "0001.00", "3.141592"
		}).forEach(strVal ->
                    System.out.println(strVal + " = " +  processor.getName(strVal)));
		
    printBigNumber();
		

	}


}