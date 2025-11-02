package com.abm.mainet.cms.ui.controller;

import java.awt.Color;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Serializable;
import java.security.SecureRandom;
import java.util.List;

import javax.imageio.ImageIO;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.cms.domain.Feedback;
import com.abm.mainet.cms.service.IFeedBackService;
import com.abm.mainet.cms.ui.model.CitizenFeedBackModel;
import com.abm.mainet.cms.ui.validator.CitizenFeedbackFormValidator;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.ui.controller.AbstractEntryFormController;
import com.abm.mainet.common.ui.view.JsonViewObject;
import com.abm.mainet.common.util.ApplicationSession;
import com.abm.mainet.common.util.UserSession;

/**
 * @author swapnil.shirke
 */
@Primary
@Controller
@RequestMapping("CitizenFeedBack.html")
public class CitizenFeedBackController extends AbstractEntryFormController<CitizenFeedBackModel> implements Serializable {
    private static final long serialVersionUID = 9115879029948860472L;

    @Autowired
    private IFeedBackService iFeedBackService;

    @RequestMapping(method = RequestMethod.GET)
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        getModel().setEntity(getModel().getcheckLoginStatus());
        getModel().setFeedback(getModel().getcheckLoginStatus());
        final Employee employee = UserSession.getCurrent().getEmployee();
        if (null != employee && null != employee.getLoggedIn()
                && employee.getLoggedIn().equalsIgnoreCase(MainetConstants.Common_Constant.NO)
                && employee.getEmploginname()
                        .equalsIgnoreCase(ApplicationSession.getInstance().getMessage("citizen.noUser.loginName"))) {
            return new ModelAndView(getViewName(), MainetConstants.FORM_NAME, getModel());
        } else {
            return new ModelAndView("CitizenFeedbackLogin", MainetConstants.FORM_NAME, getModel());
        }
    }

    @RequestMapping(params = "sendfeedback", method = RequestMethod.POST)
    public ModelAndView sendFeedBack(final HttpServletRequest httpServletRequest) {
        final BindingResult bindingResult = bindModel(httpServletRequest);

        final CitizenFeedBackModel model = getModel();
        model.setEntity(model.getFeedback());

        model.validateBean(model.getEntity(), CitizenFeedbackFormValidator.class);

        String cookiesforaccessibility = null;
        final Cookie[] cookies = httpServletRequest.getCookies();

        for (final Cookie cookie : cookies) {
            if ((cookie.getName() != null) && cookie.getName().equalsIgnoreCase("accessibility")) {
                cookiesforaccessibility = cookie.getValue();
            }
        }

        if (httpServletRequest.getSession().getAttribute("captcha").equals(model.getCaptchaSessionLoginValue())
                || (cookiesforaccessibility != null && cookiesforaccessibility.equalsIgnoreCase(MainetConstants.AUTH))) {

        } else {

            return jsonResult(JsonViewObject
                    .failureResult(getApplicationSession()
                            .getMessage("citizen.login.reg.captha.valid.error")));
        }

        if (!bindingResult.hasErrors()) {
            iFeedBackService.saveFeedback(getModel().getEntity());

            sessionCleanup(httpServletRequest);
            return new ModelAndView(getViewName(), MainetConstants.FORM_NAME, getModel());
        }
        return defaultResult();
    }

    @RequestMapping(params = "publishFeedBack", method = RequestMethod.GET)
    public ModelAndView getFeedback(final HttpServletRequest httpServletRequest) {
        List<Feedback> publishFeedBackList = iFeedBackService
                .getAllPublishFeedback(UserSession.getCurrent().getOrganisation().getOrgid(), MainetConstants.PUBLISH);

        ModelAndView mv = new ModelAndView("CitizenPublishFeedback", MainetConstants.FORM_NAME, getModel());
        mv.addObject("publishFeedBackList", publishFeedBackList);
        return mv;
    }

    @RequestMapping(method = RequestMethod.GET, params = "captcha")
    public void GlobalPolicy(final HttpServletRequest httpServletRequest, final HttpServletResponse response,
            @RequestParam final String id) {

        final ApplicationSession session = ApplicationSession.getInstance();
        final int width = 150;
        final int height = 50;
        char[] alphNum;
        try {
            final BufferedImage bufferedImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
            final Graphics2D g2d = bufferedImage.createGraphics();
            final Font font = new Font("Georgia", Font.BOLD, 20);
            g2d.setFont(font);
            final RenderingHints rh = new RenderingHints(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            rh.put(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
            g2d.setRenderingHints(rh);
            final GradientPaint gp = new GradientPaint(0, 0,
                    Color.LIGHT_GRAY, 0, height / 2, Color.white, true);
            g2d.setPaint(gp);
            g2d.fillRect(0, 0, width, height);
            g2d.setColor(new Color(51, 51, 51));
            if (session.getMessage("captcha.enable").equalsIgnoreCase(MainetConstants.MENU.FALSE)) {
                alphNum = MainetConstants.NO_CAPTCHA_GENERATE_VALUE.toCharArray();
            } else {
                alphNum = MainetConstants.CAPTCHA_GENERATE_VALUE.toCharArray();
            }
            final SecureRandom rnd = new SecureRandom();
            final StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 4; i++) {
                sb.append(alphNum[rnd.nextInt(alphNum.length)]);
            }
            final String generatedCaptcha = sb.toString();
            httpServletRequest.getSession().setAttribute("captcha", generatedCaptcha);
            final char[] charArray = generatedCaptcha.toCharArray();
            int x = 0;
            int y = 0;
            for (int i = 0; i < charArray.length; i++) {
                x += 10 + (Math.abs(rnd.nextInt()) % 15);
                y = 20 + (Math.abs(rnd.nextInt()) % 20);
                g2d.drawChars(charArray, i, 1, x, y);
            }
            g2d.dispose();
            response.setContentType(MainetConstants.GrievanceConstants.CONTENT_TYPE_PNG);
            final OutputStream os = response.getOutputStream();
            ImageIO.write(bufferedImage, MainetConstants.GrievanceConstants.PNG, os);
            os.close();

        } catch (final IOException e) {
            logger.error(e);
        }
    }
}
