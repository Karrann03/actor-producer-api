 package com.kv.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kv.service.IActorMgmtService;
import com.kv.vo.ActorVO;

@RestController
@RequestMapping("/Actor-api")
public class ActorOperationsController {
	
	@Autowired
	private IActorMgmtService actorService;

	@PostMapping("/save")
	public ResponseEntity<String> saveActor(@RequestBody ActorVO vo) {
		try {
			String msg = actorService.registerActor(vo);
			return new ResponseEntity<String>(msg,HttpStatus.CREATED);
		} catch(Exception e) {
			return new ResponseEntity<String>(e.getMessage(),HttpStatus.CREATED);
		}
	}
	
	@PostMapping("/saveAll")
	public ResponseEntity<String> saveAllActor(@RequestBody List<ActorVO> vo) {
		try {
			String msg = actorService.registerActors(vo);
			return new ResponseEntity<String>(msg,HttpStatus.CREATED);
		} catch(Exception e) {
			return new ResponseEntity<String>(e.getMessage(),HttpStatus.CREATED);
		}
	}
	
	@GetMapping("/show")
	public ResponseEntity<?> showAllActors() {
		try {
			List<ActorVO> vo = actorService.ShowAllActors();
			return new ResponseEntity<List<ActorVO>>(vo,HttpStatus.OK);
		} catch(Exception e) {
			return new ResponseEntity<String>(e.getMessage(),HttpStatus.OK);				
		}
	}
	
	@GetMapping("/show/{id}")
	public ResponseEntity<?> showActorById(@PathVariable Integer id) {
		try {
			ActorVO vo = actorService.showActorsById(id);
			return new ResponseEntity<ActorVO>(vo,HttpStatus.OK);
		}catch(Exception e) {
			return new ResponseEntity<String>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@PatchMapping("/update/{hikePercent}/{id}")
	public ResponseEntity<String> updateRenumeration(@PathVariable double hikePercent,
													 	@PathVariable int id) {
			String msg = actorService.updateRenumerationByActors(hikePercent, id);
		return new ResponseEntity<String>(msg,HttpStatus.OK);
	}
	
	@PatchMapping("/updateActors/{addrs}/{hikePercent}")
	public ResponseEntity<String> updateRenumeration( @PathVariable String addrs ,@PathVariable double hikePercent
													 	) {
			String msg = actorService.updateActorsRenumerationByCategory(addrs, hikePercent);
		return new ResponseEntity<String>(msg,HttpStatus.OK);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteById(@PathVariable int id) {
		
		String msg = actorService.deleteById(id);
		return new ResponseEntity<String>(msg,HttpStatus.OK);
	}
}