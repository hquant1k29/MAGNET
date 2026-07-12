public class GPTCloneBench  {

public static void main(String... args)  {
	
    processor = new DefaultProcessor ();
		
    List<String> strValues = Arrays.asList("0", "1.30", "0001.00", "3.141592");
		
    strValues.forEach(str -> System.out.println(str + "=" + processor.getName(str)));
		

	}


}