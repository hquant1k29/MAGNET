public class GPTCloneBench  {

public void tick (float delta)  {
	
    Entity removeEntity = null;
		
    Iterator<Entity> e = entities.iterator();
		
    while (e.hasNext())  {
		
        Entity currentEntity = e.next();
			
        currentEntity.tick (delta);
			
        if (currentEntity.checkStrength ())  {
			
            removeEntity = currentEntity;
				
            break;
				
        
			}
    
		}
    if (removeEntity != null)  {
		
        entities.remove (removeEntity);
			
    
		}
    player.tick (delta);
		

	}


}