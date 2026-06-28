package com.getac.gss.web.m3000.m3300;

import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.upload.FormFile;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.ServletRequestDataBinder;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

@Controller
public class M3340CreateRMAController {

    private static final String FORM_ATTRIBUTE = "m3340CreateRMAForm";

    private final ActionMapping actionMapping;

    public M3340CreateRMAController() {
        this.actionMapping = buildActionMapping();
    }

    @RequestMapping(value = {"/m3340CreateRMAAction", "/m3340CreateRMAAction.do"}, method = {RequestMethod.GET, RequestMethod.POST})
    public void m3340CreateRMAAction(HttpServletRequest request, HttpServletResponse response) throws Exception {
        M3340CreateRMAActionForm form = new M3340CreateRMAActionForm();
        bindForm(request, form);
        request.setAttribute(FORM_ATTRIBUTE, form);

        ActionForward forward = new M3340CreateRMAAction().execute(actionMapping, form, request, response);
        if (forward == null || response.isCommitted()) {
            return;
        }

        request.setAttribute(FORM_ATTRIBUTE, form);
        dispatch(forward, request, response);
    }

    private void bindForm(HttpServletRequest request, M3340CreateRMAActionForm form) throws IOException {
        ServletRequestDataBinder binder = new ServletRequestDataBinder(form, FORM_ATTRIBUTE);
        binder.setDisallowedFields("poFile", "problemPicture");
        binder.bind(request);

        if (request instanceof MultipartHttpServletRequest) {
            MultipartHttpServletRequest multipartRequest = (MultipartHttpServletRequest) request;
            bindMultipartFile(multipartRequest.getFile("poFile"), form::setPoFile);
            bindMultipartFile(multipartRequest.getFile("problemPicture"), form::setProblemPicture);
        }
    }

    private void bindMultipartFile(MultipartFile multipartFile, FormFileSetter setter) throws IOException {
        if (multipartFile == null || multipartFile.isEmpty()) {
            return;
        }
        setter.set(new MultipartFormFileAdapter(multipartFile));
    }

    private void dispatch(ActionForward forward, HttpServletRequest request, HttpServletResponse response) throws Exception {
        String path = forward.getPath();
        if (forward.getRedirect()) {
            response.sendRedirect(buildRedirectTarget(request, path));
            return;
        }
        request.getRequestDispatcher(path).forward(request, response);
    }

    private String buildRedirectTarget(HttpServletRequest request, String nextPage) {
        if (nextPage.startsWith("http://") || nextPage.startsWith("https://")) {
            return nextPage;
        }

        String contextPath = request.getContextPath();
        if (nextPage.startsWith("/")) {
            return contextPath + nextPage;
        }
        return contextPath + "/" + nextPage;
    }

    private ActionMapping buildActionMapping() {
        ActionMapping mapping = new ActionMapping();
        mapping.setName(FORM_ATTRIBUTE);
        mapping.setPath("/m3340CreateRMAAction");
        mapping.setScope("request");
        mapping.setType(M3340CreateRMAAction.class.getName());
        mapping.setValidate(false);

        mapping.addForwardConfig(new ActionForward("errormsg", "/ErrorMsg.jsp", false));
        mapping.addForwardConfig(new ActionForward("m3340CreateRMAProduct", "/GUSAWeb/web/pages/M3340CreateRMAProduct.jsp", false));
        mapping.addForwardConfig(new ActionForward("m3340CreateRMAAddress", "/GUSAWeb/web/pages/M3340CreateRMAAddress.jsp", false));
        mapping.addForwardConfig(new ActionForward("m3340CreateRMAProblem", "/GUSAWeb/web/pages/M3340CreateRMAProblem.jsp", false));
        mapping.addForwardConfig(new ActionForward("m3340CreateRMAShipment", "/GUSAWeb/web/pages/M3340CreateRMAShipment.jsp", false));
        mapping.addForwardConfig(new ActionForward("m3340CreateRMAConfirmation", "/GUSAWeb/web/pages/M3340CreateRMAConfirmation.jsp", false));
        mapping.addForwardConfig(new ActionForward("m3340CreateRMASuccess", "/GUSAWeb/web/pages/M3340CreateRMASuccess.jsp", false));
        mapping.addForwardConfig(new ActionForward("m3340CreateBankTransferRMAResult", "/GUSAWeb/web/pages/M3340CreateBankTransferRMAResult.jsp", false));
        mapping.addForwardConfig(new ActionForward("m3340CreatePACRMASuccess", "/GUSAWeb/web/pages/M3340CreatePACRMASuccess.jsp", false));
        mapping.addForwardConfig(new ActionForward("m3340CreateRMAFailure", "/GUSAWeb/web/pages/M3340CreateRMAFailure.jsp", false));
        mapping.addForwardConfig(new ActionForward("m3340CreateRMASuccessMail", "/M3000/M3300/M3340CreateRMASuccessMail.jsp", false));
        mapping.addForwardConfig(new ActionForward("m3340CreateQuoteResult", "/GUSAWeb/web/pages/M3340CreateQuoteResult.jsp", false));
        return mapping;
    }

    private interface FormFileSetter {
        void set(FormFile formFile);
    }

    private static final class MultipartFormFileAdapter implements FormFile {

        private String contentType;
        private String fileName;
        private byte[] fileData;

        private MultipartFormFileAdapter(MultipartFile multipartFile) throws IOException {
            this.contentType = multipartFile.getContentType();
            this.fileName = multipartFile.getOriginalFilename();
            this.fileData = multipartFile.getBytes();
        }

        @Override
        public String getContentType() {
            return contentType;
        }

        @Override
        public void setContentType(String contentType) {
            this.contentType = contentType;
        }

        @Override
        public int getFileSize() {
            return fileData == null ? 0 : fileData.length;
        }

        @Override
        public void setFileSize(int fileSize) {
            if (fileData == null || fileData.length == fileSize) {
                return;
            }

            byte[] resized = new byte[fileSize];
            System.arraycopy(fileData, 0, resized, 0, Math.min(fileData.length, fileSize));
            fileData = resized;
        }

        @Override
        public String getFileName() {
            return fileName;
        }

        @Override
        public void setFileName(String fileName) {
            this.fileName = fileName;
        }

        @Override
        public byte[] getFileData() {
            return fileData;
        }

        @Override
        public InputStream getInputStream() {
            return new ByteArrayInputStream(fileData == null ? new byte[0] : fileData);
        }

        @Override
        public void destroy() {
            fileData = null;
            fileName = null;
            contentType = null;
        }
    }
}

