public class GPTCloneBench  {

 public void tick (float delta)  {
	
    ArrayList<Entity> removeEntities = new ArrayList<>();
		 
    for (Entity e : entities)  {
		
        e.tick (delta);
			
        if (e.checkStrength())  {
			
            removeEntities.add(e);
				
            break;
				
        
			}
    
		}	
    for (Entity removeEntity : removeEntities)  {
			
        entities.remove(removeEntity);
				
    
		}
    player.tick (delta);
		

	}


}