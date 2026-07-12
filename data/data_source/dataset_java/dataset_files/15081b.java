public class GPTCloneBench  {

public ResponseEntity<?> match(
    @PathVariable String matchId, 
    @RequestBody String body, 
    HttpServletRequest request, 
    HttpServletResponse response)  {
	
    
    Optional<Product> productOptional = productSvc.findById(request.getProductId());
		
    if(productOptional.isPresent())  {
		
        return ResponseEntity.ok(productOptional.get());
			
    
		}
    else {
		
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
			
    
		}

	}


}