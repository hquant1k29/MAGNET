public class GPTCloneBench  {

 public void tick(float delta)  {
	
    List<Entity> removeEntities = new ArrayList<>();
		
    entities.forEach(e ->  {
		
        e.tick(delta);
			
        if (e.checkStrength()) removeEntities.add(e);
			
    
		});
		
    entities.removeAll(removeEntities);
		
    player.tick(delta);
		

	}


}