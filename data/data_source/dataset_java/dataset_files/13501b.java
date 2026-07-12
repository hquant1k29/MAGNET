public class GPTCloneBench  {

 public static void main(String[] args)  {
	
ArrayDeque<String[]> queue = new ArrayDeque<String[]>();
		
queue.add(new String[]  {
		"Asia", "Europe", "Africa", "Australia", "South America", "North America"
		});
		
queue.add(new String[]  {
		"teacher", "doctor", "lawyer"
		});
		
queue.add(new String[]  {
		"Apple", "Samsung"
		});
		
queue.add(new String[]  {
		"Lisa", "Peter", "Sam", "Jack"
		});
		
queue.add(new String[]  {
		"Engineer", "Professor", "Dentist", "Driver"
		});
		
queue.add(new String[]  {
		"male", "female"
		});
		
queue.add(new String[]  {
		"1", "2", "3", "4"
		});
		
Scanner sc = new Scanner(System.in);
		
int index = sc.nextInt();
		
for (int i = 0;
		 i < index;
		 i++) queue.add(queue.remove());
		
queue.forEach(arr -> System.out.println(String.join(" ", arr)));
		

	}


}