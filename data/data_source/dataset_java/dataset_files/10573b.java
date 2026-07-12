public class GPTCloneBench  {

public static void main(String[] args) {
	
LinkedList<String[]> array = new LinkedList<String[]>();
		
array.add(new String[]  {
		"continent", "Asia", "Europe", "Africa", "Australia", "South America", "North America"
		});
		
array.add(new String[]  {
		"profession", "teacher", "doctor", "lawyer"
		});
		
array.add(new String[]  {
		"brand", "apple", "samsung"
		});
		
array.add(new String[]  {
		"name", "lisa", "peter", "susan", "jack"
		});
		
array.add(new String[]  {
		"profession", "engineer", "professor", "dentist", "driver"
		});
		
array.add(new String[]  {
		"sex", "male", "female"
		});
		
array.add(new String[]  {
		"experience", "value", "1", "2", "3", "4"
		});
		
Scanner sc = new Scanner(System.in);
		
int index = sc.nextInt();
		
Collections.rotate(array.subList(0, index), -1);
		
array.forEach(strArr ->  {
		 for (String s: strArr) System.out.print(s + " ");
			 System.out.println();
		});
		

	}


}