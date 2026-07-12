public class GPTCloneBench  {

 public ResponseEntity<?> match(@PathVariable  String matchId,@RequestBody Product p, HttpServletRequest request, HttpServletResponse response)  {
	
    Product product;
		
    try  {
		
        product = service.getProduct(matchId, p, request);
			
    
		} catch (Exception ex)  {
		
        return new ResponseEntity<String>(HttpStatus.BAD_REQUEST);
			
    
		}
    return new ResponseEntity(product, HttpStatus.OK);
		
 
	}


}