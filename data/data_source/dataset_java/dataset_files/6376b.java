public class GPTCloneBench  {

public ResponseEntity<?> match(@PathVariable String matchId, @RequestBody String body, HttpServletRequest request, HttpServletResponse response)  {
	
    try  {
		
       Product p = service.findProduct(request.getProductId());
			
       return new ResponseEntity<>(p, HttpStatus.OK);
			
    
		} catch (Exception ex)  {
		
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
			
    
		}

	}


}