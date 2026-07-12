public class GPTCloneBench  {

public ResponseEntity < ? > match (@PathVariable
String matchId,@RequestBody
String body, HttpServletRequest request, HttpServletResponse response)  {
	
    Product p;
		
    String productId = request.getProductId ();
		
    try  {
		
        p = service.getProduct(productId);
			
    
		} catch (Exception ex)  {
		
        return new ResponseEntity < String > (HttpStatus.BAD_REQUEST);
			
    
		}
    return new ResponseEntity (p, HttpStatus.OK);
		

	}


}