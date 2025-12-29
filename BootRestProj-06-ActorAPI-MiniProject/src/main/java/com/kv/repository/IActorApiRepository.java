package com.kv.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.kv.entity.ActorEntity;

import jakarta.transaction.Transactional;

public interface IActorApiRepository extends JpaRepository<ActorEntity, Integer> {

	@Query("update ActorEntity set renumeration= renumeration+(renumeration *:hikePercent/100.0) where addrs=:addrs")
	@Modifying
	@Transactional
	public int updateActorsRenumaerationByCategory(double hikePercent, String addrs);
}
