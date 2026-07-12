public class GPTCloneBench  {

 public boolean onOptionsItemSelected(MenuItem item)  {
	
    if (item.getItemId() != android.R.id.home)  {
		
        return super.onOptionsItemSelected(item);
			
    
		}
    if (getParentActivityIntent() == null) {
		
        Log.e(TAG, "Parent Activity not available!");
			
        onBackPressed();
			
    
		} else  {
		
        NavUtils.navigateUpFromSameTask(this);
			
    
		}    return true;
		

	}


}