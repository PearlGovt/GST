package com.GST.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.GST.Dao.GSTDao;
import com.GST.Entity.GSTEntity;

@Service
public class GSTService {
	@Autowired
	GSTDao gd;
	public String postAll(List<GSTEntity> gst) {
		return gd.postAll(gst);
	}
	public Integer getPer(Integer p) {
		return gd.getPer(p);
	}
}
