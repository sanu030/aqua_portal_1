package com.abm.mainet.eip.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.domain.PageMaster;
import com.abm.mainet.eip.dao.IHitCounterDao;

@Service
public class HitCounterService implements IHitCounterService {

    @Autowired
    IHitCounterDao iHitCounterDao;

    @Override
    @Transactional
    public PageMaster getPageMaster(final Long pageId) {
        return iHitCounterDao.getPageMaster(pageId);
    }

    @Override
    @Transactional
    public void updateCount(final Long pageId, final PageMaster counter) {
    	Long totalCount;
    	if(counter!=null && counter.getTotalCount()!=null)
          totalCount = counter.getTotalCount();
    	else {
    		totalCount=0L;
    	}
        counter.setTotalCount(totalCount + 1);
        iHitCounterDao.updateCount(counter);
    }

    @Override
    @Transactional
    public Long getFinalCountOfHits(final Long pageId) {
        return iHitCounterDao.getFinalCountOfHits(pageId);
    }

    @Override
    @Transactional
    public boolean pageIdExist(final Long pageId) {
        return iHitCounterDao.pageIdExist(pageId);
    }
}
