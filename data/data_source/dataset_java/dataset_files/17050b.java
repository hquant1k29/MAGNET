public class GPTCloneBench  {

public static void main(String...args) {
	
    processor = new DefaultProcessor();
		
    String [] strValues = new String []  {
		"0", "1.30", "0001.00", "3.141592"
		};
    for(String strValue : strValues) {
		
        System.out.println(strValue + " = " + processor.getName(strValue));
			
    
		}

	}


}