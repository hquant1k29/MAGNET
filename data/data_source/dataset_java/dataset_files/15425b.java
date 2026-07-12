public class GPTCloneBench  {

public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults)  {
	
    super.onRequestPermissionsResult(requestCode, permissions, grantResults);
		
    switch (requestCode)  {
		
        case REQUEST_CODE_A:  {
			
            if (grantResults.length > 0
                    && grantResults[0] == PackageManager.PERMISSION_GRANTED)  {
				
                executeMethodA();
					
            
				} else  {
				
                showRationaleA();
					
            
				}
            break;
				
        
			}        case REQUEST_CODE_B:  {
			
            if (grantResults.length > 0
                    && grantResults[0] == PackageManager.PERMISSION_GRANTED)  {
				
                executeMethodB();
					
            
				} else  {
				
                showRationaleB();
					
            
				}
            break;
				
        
			}        default:
            break;
			
    
		}

	}


}