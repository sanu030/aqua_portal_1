package com.abm.mainet.eip.dao;

import java.util.List;

import javax.persistence.NoResultException;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.dao.AbstractDAO;
import com.abm.mainet.domain.PageMaster;

@Repository
public class HitCounterDao extends AbstractDAO<PageMaster> implements IHitCounterDao {

    private static final Logger LOGGER = LoggerFactory.getLogger(HitCounterDao.class);

    private static final PageMaster PageMaster = null;

    @Override
    public PageMaster getPageMaster(final Long pageId) {

        try {
            final Query query = createQuery("select m  from  PageMaster m  where m.org = :pageId ");
            query.setParameter("pageId", pageId);

            return (PageMaster) query.getSingleResult();
        }

        catch (final NoResultException nre) {
            LOGGER.error(MainetConstants.ERROR_OCCURED, nre);
            return PageMaster;
        }
    }

    @Override
    public void updateCount(final PageMaster counter) {
        try {
            entityManager.merge(counter);
        } catch (final Exception e) {
            LOGGER.error("Error occurred while updating page count", e);
        }
    }

    @Override
    public Long getFinalCountOfHits(final Long pageId) {
    	Long count = 0L;
    	final Query query = createQuery("select phm from PageMaster phm where phm.org=:pageId ");
    	query.setParameter("pageId", pageId);
    	try {
    		List<PageMaster> pageMsterList = query.getResultList();
    		if (pageMsterList != null && !pageMsterList.isEmpty()) {
    			count = pageMsterList.get(0).getTotalCount();
    		}
    	} catch (Exception ex) {
    		LOGGER.warn("Error occurred while getFinalCountOfHits count", ex);
    	}
    	return count;
    }

    @Override
    public boolean pageIdExist(final Long pageId) {
        final Query query = createQuery("select count(*) from PageMaster pm  where pm.org=:pageId");
        query.setParameter("pageId", pageId);
        final Long count = (Long) query.getSingleResult();
        return count > 0L ? true : false;
    }

}
