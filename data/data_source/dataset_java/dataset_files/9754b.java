public class GPTCloneBench  {

public void onRequestPermissionsResult (int requestCode, String [] permissions, int [] grantResults) 
 {
	
    if(requestCode == REQUEST_CODE_CAMERA)
     {
		
        if(grantResults[0] == PackageManager.PERMISSION_GRANTED)
         {
			
            
        
			} else 
         {
			
            
        
			}   
    
		}
    else
     {
		
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
			
    
		}
    

	}


}