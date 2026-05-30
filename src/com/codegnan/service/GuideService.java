package com.codegnan.service;

import java.util.List;
import com.codegnan.beans.Guide;
import com.codegnan.exception.GuideNotFoundException;

public interface GuideService {
	void addGuide(Guide guide);
	List<Guide> getAll();
	Guide getGuideByID(int id) throws GuideNotFoundException;
	void updateGuide(Guide guide) throws GuideNotFoundException;
	void deleteGuide(int id) throws GuideNotFoundException;
}
