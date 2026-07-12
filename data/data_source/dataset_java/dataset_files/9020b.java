public class GPTCloneBench  {

public ResponseEntity<?> match(@PathVariable String matchId, @RequestBody String body, HttpServletRequest request, HttpServletResponse response)  {
	
    try  {
		
        Product p = service.getObject(Product.class, request.getProductId());
			
    
		} catch (Exception ex)  {
		
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
			
    
		}
    return new ResponseEntity<>(p, HttpStatus.CREATED);
		

	}


}