public class GPTCloneBench  {

 public boolean onOptionsItemSelected(MenuItem item)  {
	
    int id = item.getItemId();
		
    if(id == android.R.id.home)  {
		
        if(getParentActivityIntent() == null)  {
			
            onBackPressed();
				
            Log.v(TAG, "Parent Activity not defined!");
				
        
			} else  {
			
            NavUtils.navigateUpFromSameTask(this);
				
        
			}
        return true;
			
    
		}
    return super.onOptionsItemSelected(item);
		

	}


}