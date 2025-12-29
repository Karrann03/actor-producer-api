package com.kv.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kv.entity.ActorEntity;
import com.kv.repository.IActorApiRepository;
import com.kv.vo.ActorVO;

@Service
public class ActorMgmtServcieImpl implements IActorMgmtService {

	@Autowired
	private IActorApiRepository actorRepo;

	@Override
	public String registerActor(ActorVO vo) {
		
		
		//convert Vo to Entity
		
		ActorEntity entity = new ActorEntity();
		BeanUtils.copyProperties(vo, entity);
		
		//save the object
		ActorEntity act = actorRepo.save(entity);
		return "Actor is Saved With ID Value : " + act.getAid();
	}

	@Override
	public String registerActors(List<ActorVO> listVo) {
			//convert vo to Entity
		List<ActorEntity> listEntity = new ArrayList<ActorEntity>();
		listVo.forEach(vo->{
			ActorEntity entity = new ActorEntity();
			BeanUtils.copyProperties(vo, entity);
			listEntity.add(entity);
		});
		//use Repo
		List<ActorEntity> savedEntity = actorRepo.saveAll(listEntity);
		
			List<Integer> list = savedEntity.stream().map(ActorEntity::getAid).toList();
		return savedEntity.size() + "Actors are saved " + list.size();
	}

	@Override
	public List<ActorVO> ShowAllActors() {

		List<ActorEntity> entities = actorRepo.findAll();
		
		List<ActorVO> vos = new ArrayList<ActorVO>();
		
		entities.forEach(entity->{
			ActorVO Vo = new ActorVO();
			BeanUtils.copyProperties(entity, Vo);
			vos.add(Vo);
		});
		return vos;
	}

	@Override
	public ActorVO showActorsById(int id) {
		ActorEntity entity = actorRepo.findById(id).orElseThrow(()-> new RuntimeException());
		ActorVO vo = new ActorVO();
		BeanUtils.copyProperties(entity, vo);
		return vo;
	}

	@Override
	public String updateRenumerationByActors(double hikePercent, int id) {
		ActorEntity entity = actorRepo.findById(id).orElseThrow(()-> new RuntimeException());
		entity.setRenumeration(entity.getRenumeration()+entity.getRenumeration()*hikePercent);
		ActorEntity vo = actorRepo.save(entity);
		return "Actor" + vo.getAid()+" Renumeration is Updated by Hike Percent : " + hikePercent;
	}
	
	@Override
	public String updateActor(ActorVO vo) {
	
		return null;
	}
	
	@Override
	public String updateActorsRenumerationByCategory(String addrs, double hikePercent) {
		int count = actorRepo.updateActorsRenumaerationByCategory(hikePercent, addrs);
		return count + " no of Actors Are Updated";
	}

	@Override
	public String deleteById(int id) {
		 actorRepo.deleteById(id);
		return "Actor is Deleted whose ID No. is " + id;
	}
}
