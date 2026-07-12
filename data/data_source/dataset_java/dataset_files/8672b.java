public class GPTCloneBench  {

@Override
protected void onActivityResult(int req_code, int res_code, Intent data) {
	
    super.onActivityResult(req_code, res_code, data);
		
    if (req_code == TAKE_PICTURE) {
		
        try  {
			
            Bitmap picture = BitmapFactory.decodeFile(dirPath+"pic.jpg");
				
            imgPreview.setImageBitmap(picture);
				
        
			} catch (Exception e) {
			
            e.getMessage();
				
        
			}
    
		}

	}


}