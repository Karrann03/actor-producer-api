package com.kv.service;


import java.util.List;

import com.kv.vo.ActorVO;

public interface IActorMgmtService {

	public String registerActor(ActorVO vo);
	public String registerActors(List<ActorVO> listVo);
	public List<ActorVO> ShowAllActors();
	public ActorVO showActorsById(int id);
	public String updateRenumerationByActors(double hikePercent, int id);
	public String updateActor(ActorVO vo);
	public String updateActorsRenumerationByCategory(String addrs,double hikePercent);
	public String deleteById(int id);
}
