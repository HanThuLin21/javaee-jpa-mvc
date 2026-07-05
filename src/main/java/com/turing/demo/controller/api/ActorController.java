package com.turing.demo.controller.api;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.turing.demo.controller.api.common.ApiUtil;
import com.turing.demo.controller.api.dto.ApiSuccessResponse;
import com.turing.demo.controller.api.dto.SuccessCode;
import com.turing.demo.controller.api.exception.BeanValidationException;
import com.turing.demo.controller.api.exception.ResourceNotFoundException;
import com.turing.demo.model.dto.ActorDto;
import com.turing.demo.service.ActorService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/actors")
public class ActorController {

	@Autowired
	private ActorService actorService;
	
	@Autowired
	private ApiUtil apiUtil;
	
	@GetMapping
	ResponseEntity<ApiSuccessResponse<List<ActorDto>>> getAllActors(){
		List<ActorDto>actors = this.actorService.getAllActors();
		return this.apiUtil.buildSuccessResponse(HttpStatus.OK,SuccessCode.SUCCESS.toString(),"Actors List ok", actors);
	}
	
	@GetMapping("/{id}")
	ResponseEntity<ApiSuccessResponse<ActorDto>> getActor(@PathVariable Long id){
		Optional<ActorDto> actor = this.actorService.getActorById(id);
		System.out.println("Actor "+ actor);
		return actor.map(a -> this.apiUtil.buildSuccessResponse(HttpStatus.OK,SuccessCode.SUCCESS.toString(),"Actor ok", a)).orElseThrow(()->new ResourceNotFoundException("Actor "+id+" not found"));
	}
	
	@PostMapping
	ResponseEntity<ApiSuccessResponse<ActorDto>> saveActor(@Valid @RequestBody ActorDto actorDto,BindingResult bindingResult) throws BeanValidationException{
		if(bindingResult.hasErrors()) {
			throw new BeanValidationException(bindingResult.getAllErrors());
		}else {
			ActorDto savedActor = this.actorService.saveActor(actorDto);
			return this.apiUtil.buildSuccessResponse(HttpStatus.CREATED,SuccessCode.SUCCESS.toString(),"Actor created", savedActor);
		}
	}
	
	@PutMapping("/{id}")
	ResponseEntity<ApiSuccessResponse<ActorDto>> updateActor(@PathVariable Long id,@Valid @RequestBody ActorDto dto,BindingResult bindingResult) throws BeanValidationException{
		if(bindingResult.hasErrors()) {
			throw new BeanValidationException(bindingResult.getAllErrors());
		}else {
			ActorDto updatedActor = this.actorService.updateActor(id,dto);
			return this.apiUtil.buildSuccessResponse(HttpStatus.OK,SuccessCode.SUCCESS.toString(),"Actor updated",updatedActor);
		}
	}
	
	@DeleteMapping("/{id}")
	ResponseEntity<ApiSuccessResponse<ActorDto>> deleteActor(@PathVariable Long id){
		ActorDto deletedActor = this.actorService.deleteActor(id);
		return this.apiUtil.buildSuccessResponse(HttpStatus.OK,SuccessCode.SUCCESS.toString(),"deleted ok",deletedActor);
	}
	
}
