public class GPTCloneBench  {

 public void tick(float delta)  {
	
    int index = 0;
		
    boolean isRemoved = false;
		
    for (int i = 0;
		 i < entities.size();
		 i++)  {
		
        entities.get(i).tick(delta);
			
        if (!isRemoved && entities.get(i).checkStrength())  {
			
            index = i;
				
            isRemoved = true;
				
        
			}
    
		}
    if (isRemoved) entities.remove(index);
		
    player.tick(delta);
		

	}


}