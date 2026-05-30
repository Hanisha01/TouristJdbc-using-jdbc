package com.codegnan.dao;

import java.util.List;
import com.codegnan.beans.Guide;
import com.codegnan.exception.GuideNotFoundException;

public interface GuideDao {
	void save(Guide guide);
	List<Guide> findAll();
	Guide findByID(int id) throws GuideNotFoundException;
	void update(Guide guide) throws GuideNotFoundException;
	void deleteByID(int id) throws GuideNotFoundException;
}
