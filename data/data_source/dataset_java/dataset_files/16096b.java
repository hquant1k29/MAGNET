public class GPTCloneBench  {

public boolean hasSameAncestor(String person1, String person2)  {
	
    if (allRelations.containsKey(person1) && ancestors.contains(allRelations.get(person1)))  {
		
        return allRelations.containsKey(person2) 
            && (ancestors.contains(allRelations.get(person2)) 
                || hasSameAncestor(person1, allRelations.get(person2)));
			
    
		}
    ancestors.add(allRelations.get(person1));
		
    return allRelations.containsKey(person2) && allRelations.containsKey(allRelations.get(person1)) 
            && hasSameAncestor(allRelations.get(person1), allRelations.get(person2));
		

	}


}