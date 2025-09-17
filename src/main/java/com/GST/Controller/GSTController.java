package com.GST.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.GST.Entity.GSTEntity;
import com.GST.Service.GSTService;

@RestController
@RequestMapping(value = "/gst/api")
public class GSTController {
	@Autowired
	GSTService gs;
	@PostMapping(value = "/postAll")
	public String postAll(@RequestBody List<GSTEntity> gst) {
		return gs.postAll(gst);
	}
	@GetMapping(value="/getPer/{p}")
	public Integer getPer(@PathVariable Integer p) {
		return gs.getPer(p);
	}

}
