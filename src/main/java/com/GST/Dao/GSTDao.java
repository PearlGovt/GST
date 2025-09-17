package com.GST.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.GST.Entity.GSTEntity;
import com.GST.Repository.GSTRepository;

@Repository
public class GSTDao {
	@Autowired
	GSTRepository gr;
	public String postAll(List <GSTEntity> gst) {
		gr.saveAll(gst);
		return "GST Saved Successfull";
	}
	public Integer getPer(Integer p) {
		return gr.getPer(p);
	}

}
