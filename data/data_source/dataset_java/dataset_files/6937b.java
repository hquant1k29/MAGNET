public class GPTCloneBench  {

public boolean onOptionsItemSelected(MenuItem item)  {
	
    if(item.getItemId() == android.R.id.home)  {
		
        if(getParentActivityIntent()==null)  {
			
            Log.e(TAG, "No Parent Activity defined!");
				
            onBackPressed();
				
        
			} else  {
			
            NavUtils.navigateUpFromSameTask(this);
				
        
			}
        return true;
			    
		}
    return super.onOptionsItemSelected(item);
		

	}


}