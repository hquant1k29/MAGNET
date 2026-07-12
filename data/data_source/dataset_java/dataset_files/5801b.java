public class GPTCloneBench  {

private void parseComments(InputStream in, Workbook workbook)  {
	
    try  {
		
        DefaultHandler handler = getCommentHandler(workbook);
			
        SAXParser saxParser = getSAXParser();
			
         try  {
			
            saxParser.parse(in, handler);
				
        
			} catch (Exception e)  {
			
             e.printStackTrace();
				
        
			} 
    
		} catch (Exception e)  {
		
        e.printStackTrace();
			
    
		}

	}


}