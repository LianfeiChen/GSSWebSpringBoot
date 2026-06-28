package com.mitac.struts;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ExceptionHandler;
import org.apache.struts.config.ExceptionConfig;
import org.apache.struts.chain.commands.InvalidPathException;

public class InvalidPathLogHandler  extends ExceptionHandler {

    @Override
    public ActionForward execute(Exception ex, ExceptionConfig ae,
                                 ActionMapping mapping, ActionForm formInstance,
                                 HttpServletRequest request, HttpServletResponse response)
            throws ServletException {

        if (ex instanceof InvalidPathException) {
            InvalidPathException ipe = (InvalidPathException) ex;
            // Get and print the exact invalid path
            String badPath = ipe.getPath();
            System.out.println("ALERT: User attempted to access an invalid Struts path: " + badPath);

            // Optional: Store it in request scope to display on your error JSP page
//            request.setAttribute("invalidPath", badPath);
        }

        // Delegate to standard processing (forwarding to the path specified in struts-config)
        return super.execute(ex, ae, mapping, formInstance, request, response);
    }
}