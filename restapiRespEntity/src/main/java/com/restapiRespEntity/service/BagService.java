package com.restapiRespEntity.service;

import java.util.List;
import java.util.Optional;

import com.restapiRespEntity.entity.Bag;

public interface BagService {

	Bag saveBag(Bag bag);

	List<Bag> findAllBag();

	Optional<Bag> findBagById(int id);

	Bag updateBagById(int id, Bag bag);

	Bag updateBagColourById(int id, String name);

	void deleteBagbyId(int id);

}
