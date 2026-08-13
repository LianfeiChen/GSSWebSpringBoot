package org.apache.struts.action;

public class ActionMapping {
    public ActionForward findForward(String forwardName) {
        return new ActionForward(forwardName);
    }
}
