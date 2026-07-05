package com.turing.demo.service;

import java.util.List;
import java.util.Optional;

import com.turing.demo.model.dto.ActorDto;

public interface ActorService {
	
	List<ActorDto> getAllActors();
	Optional<ActorDto> getActorById(Long id);
	ActorDto saveActor(ActorDto actorDto);
	ActorDto updateActor(Long id, ActorDto actorDto);
	ActorDto deleteActor(Long id);
}
