public class GPTCloneBench  {

 public void tick (float delta) {
	
    List<Entity> removeEntities = new ArrayList<>();
		
	for (Entity e : entities)  {
		
		e.tick (delta);
				
		if (e.checkStrength())  {
			
			removeEntities.add(e);
				
		
			}
	
		}	
	for (Entity removeEntity : removeEntities)  {
			
		entities.remove(removeEntity);
				
	
		}
	player.tick (delta);
		

	}


}