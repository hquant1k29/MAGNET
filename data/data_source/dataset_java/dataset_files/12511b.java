public class GPTCloneBench  {

public static void main(String... args)  {
	
    processor = new DefaultProcessor();
		
    List<Long> valList = Arrays.asList(0L, 4L, 10L, 12L, 100L, 108L, 299L);
		
    valList.forEach(val -> System.out.println (val + " = " + processor.getName(val)));
		

	}


}