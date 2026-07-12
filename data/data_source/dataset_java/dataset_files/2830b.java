public class GPTCloneBench  {

 protected void onActivityResult(int requestCode, int resultCode, Intent data)  {
	
        super.onActivityResult(requestCode, resultCode, data);
		
        if (requestCode == 0)  {
		
            try  {
			
                Bitmap cameraBitmap;
				
                cameraBitmap = BitmapFactory.decodeFile(myFilesDir + "/temp.jpg");
				
                Bitmap blurredBitmap = Utils.applyBlur(cameraBitmap, 10, 
                getApplicationContext());
				
                ivPhoto.setImageBitmap(blurredBitmap);
				
            
			} catch (Exception e)  {
			
                e.printStackTrace();
				
            
			}
        
		}

	}


}