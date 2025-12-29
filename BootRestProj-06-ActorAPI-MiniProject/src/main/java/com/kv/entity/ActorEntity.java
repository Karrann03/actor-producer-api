package com.kv.entity;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Entity
@Table
@Data
@AllArgsConstructor
@NoArgsConstructor
@RequiredArgsConstructor
public class ActorEntity implements Serializable{
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer aid;
	@Column
	@NonNull
	private String name;
	@Column
	@NonNull
	private String addrs;
	@Column
	@NonNull
	private Double renumeration;
	@NonNull
	private LocalDate dob;
	
	@NonNull
	private String category;

	//metaData Properties
	@Version
	private Integer updateCount;
	@CreationTimestamp
	@Column(updatable = false)
	private LocalDateTime registeredOn;
	
	@UpdateTimestamp
	@Column(insertable = false)
	private LocalDateTime updatedOn;
	@Column
	private String createdBy= "{user-system}";
	@Column
	private String updatedBy="{user-system}";
	@Column
	private String activeSQ="active";
	
}
