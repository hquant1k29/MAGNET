public class GPTCloneBench  {

public boolean onOptionsItemSelected(MenuItem item)  {
	
    if (item.getItemId() == android.R.id.home)  {
		
        if (getParentActivityIntent() == null) {
			
            Log.e(TAG, "No Parent Activity Specified!");
				
            onBackPressed();
				
        
			} else  {
			
            navigateUp();
				
        
			}
        return true;
			
    
		}
    return super.onOptionsItemSelected(item);
		

	}


}