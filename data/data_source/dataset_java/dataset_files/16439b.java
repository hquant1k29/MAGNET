public class GPTCloneBench  {

static void merge(int[] a, int[] l, int[] r)  {
	
    List<Integer> list1 = Arrays.stream(l).boxed().collect(Collectors.toList());
		
    List<Integer> list2 = Arrays.stream(r).boxed().collect(Collectors.toList());
		
    List<Integer> merged = new ArrayList<>();
		
    while (!list1.isEmpty() && !list2.isEmpty())  {
		
        if (list1.get(0) <= list2.get(0))  {
			
            merged.add(list1.remove(0));
				
        
			} else  {
			
            merged.add(list2.remove(0));
				
        
			}
    
		}
    merged.addAll(list1);
		
    merged.addAll(list2);
		
    for (int i = 0;
		 i < merged.size();
		 i++)  {
		
        a[i] = merged.get(i);
			
    
		}

	}


}