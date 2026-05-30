package com.codegnan.service;


import java.util.List;
import com.codegnan.beans.Guide;
import com.codegnan.dao.GuideDao;
import com.codegnan.dao.GuideDaoImpl;
import com.codegnan.exception.GuideNotFoundException;

public class GuideServiceImp implements GuideService {
	GuideDao guideDao = new GuideDaoImpl();

	@Override
	public void addGuide(Guide guide) {
		guideDao.save(guide);
	}

	@Override
	public List<Guide> getAll() {
		return guideDao.findAll();
	}

	@Override
	public Guide getGuideByID(int id) throws GuideNotFoundException {
		return guideDao.findByID(id);
	}

	@Override
	public void updateGuide(Guide guide) throws GuideNotFoundException {
		guideDao.update(guide);
	}

	@Override
	public void deleteGuide(int id) throws GuideNotFoundException {
		guideDao.deleteByID(id);
	}
}
