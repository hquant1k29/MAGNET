public class GPTCloneBench  {

public static Comparable[] findCommonElements(Comparable[][] collections)  {
	
    List<Comparable> list = new ArrayList<>(Arrays.asList(collections[0]));
		
    List<Comparable> list1 = Arrays.asList(collections[1]);
		
    List<Comparable> list2 = Arrays.asList(collections[2]);
		
    list.retainAll(list1);
		
    list.retainAll(list2);
		
    return list.toArray(new Comparable[0]);
		

	}


}