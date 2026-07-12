public class GPTCloneBench  {

public boolean hasSameAncestor(String p1, String p2)  {
	
    if (allRelations.containsKey(p1) && allRelations.containsKey(p2) && ancestors.contains(allRelations.get(p1)) && ancestors.contains(allRelations.get(p2))) return true;
		
    if (allRelations.containsKey(p1) && ancestors.contains(allRelations.get(p1))) 
        return hasSameAncestor(p1, allRelations.getOrDefault(p2, ""));
		
    ancestors.add(allRelations.get(p1));
		
    if (allRelations.containsKey(allRelations.get(p1))) 
        return hasSameAncestor(allRelations.get(p1), p2);
		
    return allRelations.containsKey(p2) && hasSameAncestor(p1, allRelations.get(p2));
		

	}


}