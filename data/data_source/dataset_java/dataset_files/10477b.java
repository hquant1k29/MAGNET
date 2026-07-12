public class GPTCloneBench  {

public static void main(String[] args) {
	
    processor = new DefaultProcessor();
		
    LongStream.of(0, 4, 10, 12, 100, 108, 299).forEach(val -> System.out.println(val + "=" + processor.getName(val)));
		

	}


}