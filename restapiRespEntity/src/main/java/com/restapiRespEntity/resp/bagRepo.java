package com.restapiRespEntity.resp;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.restapiRespEntity.entity.Bag;

@Repository
public interface bagRepo extends JpaRepository<Bag, Integer>{

}
