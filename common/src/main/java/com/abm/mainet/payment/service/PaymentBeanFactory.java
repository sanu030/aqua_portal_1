package com.abm.mainet.payment.service;

import com.abm.mainet.common.constant.MainetConstants;

/**
 * @author umashanker.kanaujiya this class are used for object creation
 */
public class PaymentBeanFactory {

    public static PaymentStrategy getInstance(final String pgName) {
        PaymentStrategy paymentStrategy = null;
        if ((pgName != null) && pgName.equalsIgnoreCase(MainetConstants.PG_SHORTNAME.PAYU)) {
            paymentStrategy = new PayuPayment();
        } else if ((pgName != null) && pgName.equalsIgnoreCase(MainetConstants.PG_SHORTNAME.HDFC)) {
            paymentStrategy = new HDFCPayment();
        } else if ((pgName != null) && pgName.equalsIgnoreCase(MainetConstants.PG_SHORTNAME.TECH_PROCESS)) {
            paymentStrategy = new TechProcessPayment();
        } else if ((pgName != null) && pgName.equalsIgnoreCase(MainetConstants.PG_SHORTNAME.MAHA_ONLINE)) {
            paymentStrategy = new MahaOnlinePayment();
        } else if ((pgName != null) && pgName.equalsIgnoreCase(MainetConstants.PG_SHORTNAME.CCA)) {
            paymentStrategy = new CCAvenue();
        } else if ((pgName != null) && pgName.equalsIgnoreCase(MainetConstants.PG_SHORTNAME.SBIEPAY)) {
            paymentStrategy = new SBIPayment();
        }
        return paymentStrategy;
    }

}
