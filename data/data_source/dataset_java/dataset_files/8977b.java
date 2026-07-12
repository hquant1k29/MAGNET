public class GPTCloneBench  {

 public boolean onOptionsItemSelected(MenuItem item)  {
	
    if(item.getItemId() != android.R.id.home)  {
		
        return super.onOptionsItemSelected(item);
			
    
		}    if(getParentActivityIntent()==null)  {
		
        onBackPressed();
			
        Log.i(TAG, "Parent Activity not found!");
			
    
		} else  {
		
        NavUtils.navigateUpFromSameTask(this);
			
    
		}    return true;
		

	}


}