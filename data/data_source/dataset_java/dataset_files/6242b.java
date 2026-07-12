public class GPTCloneBench  {

public ResponseEntity<?> match(@PathVariable String matchId, @RequestBody String body, HttpServletRequest request, HttpServletResponse response)  {
	
    Product p = null;
		
    try  {
		
       p = service.fetchProduct(request.getProductId()).orElseThrow(Exception::new);
			
    
		} catch (Exception ex)  {
		
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
			
    
		}
    return new ResponseEntity<>(p, HttpStatus.OK);
		

	}


}