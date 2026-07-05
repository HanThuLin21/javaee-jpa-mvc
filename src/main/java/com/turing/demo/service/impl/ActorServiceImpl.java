package com.turing.demo.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.turing.demo.bean.Mapper;
import com.turing.demo.controller.api.exception.ResourceNotFoundException;
import com.turing.demo.model.Actor;
import com.turing.demo.model.dto.ActorDto;
import com.turing.demo.repository.ActorDao;
import com.turing.demo.service.ActorService;

@Service
public class ActorServiceImpl implements ActorService{

	@Autowired
	private ActorDao actorDao;
	
	@Autowired
	private Mapper mapper;
	
	@Override
	public List<ActorDto> getAllActors() {
		List<Actor> actors = this.actorDao.findAll();
		return this.mapper.mapList(actors, ActorDto.class);
	}

	@Override
	public Optional<ActorDto> getActorById(Long id) {
		Optional<Actor> actor = this.actorDao.findById(id);
		return actor.map(a -> this.mapper.map(actor, ActorDto.class));
	}

	@Override
	public ActorDto saveActor(ActorDto actorDto) {
		Actor actor = this.mapper.map(actorDto, Actor.class);
		Actor savedActor = this.actorDao.save(actor);
		return this.mapper.map(savedActor, ActorDto.class);
	}

	@Override
	public ActorDto updateActor(Long id,ActorDto actorDto) {
		return  this.actorDao.findById(id)
				.map(actor -> {
					actor.setFirstName(actorDto.getFirstName());
					actor.setLastName(actorDto.getLastName());
					actor.setGender(actorDto.getGender());
					actor.setBirthDay(actorDto.getBirthDay());
					actor = this.actorDao.save(actor);
					return actor;
				})
				.map(actor -> this.mapper.map(actor, ActorDto.class))
				.orElseThrow(() -> new ResourceNotFoundException("Actor id: "+actorDto.getId()+" not found"));
	}

	@Override
	public ActorDto deleteActor(Long id) {
		return this.actorDao.findById(id)
				.map(actor -> {
					this.actorDao.deleteById(id);
					return actor;
				})
				.map(actor -> this.mapper.map(actor, ActorDto.class))
				.orElseThrow(() -> new ResourceNotFoundException("Actor id: "+ id +" not found"));
		
	}

}
