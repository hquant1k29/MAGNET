public class GPTCloneBench  {

public boolean hasSameAncestor(String firstPerson, String secondPerson)  {
	
    boolean firstValuation = allRelations.containsKey(firstPerson)
        && ancestors.contains(allRelations.get(firstPerson));
		
    boolean secondValuation = allRelations.containsKey(secondPerson)
        && ancestors.contains(allRelations.get(secondPerson));
		
    if(firstValuation && secondValuation) return true;
		
    if(firstValuation && allRelations.containsKey(allRelations.get(secondPerson))) 
        return hasSameAncestor(firstPerson, allRelations.get(secondPerson));
		
    ancestors.add(allRelations.get(firstPerson));
		
    return hasSameAncestor(allRelations.get(firstPerson), secondPerson)
        || hasSameAncestor(firstPerson, allRelations.get(secondPerson));
		

	}


}