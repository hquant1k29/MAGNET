public class GPTCloneBench  {

public boolean hasSameAncestor(String person1, String person2)  {
	
    if (!allRelations.containsKey(person1)) return false;
		
    if (!ancestors.contains(allRelations.get(person1)))  {
		
        ancestors.add(allRelations.get(person1));
			
        if (!allRelations.containsKey(allRelations.get(person1)) && !allRelations.containsKey(person2)) return false;
			
        return hasSameAncestor(allRelations.get(person1), person2) || hasSameAncestor(person1, allRelations.get(person2));
			
    
		}
    if (!allRelations.containsKey(person2)) return false;
		
    return ancestors.contains(allRelations.get(person2)) || hasSameAncestor(person1, allRelations.get(person2));
		

	}


}