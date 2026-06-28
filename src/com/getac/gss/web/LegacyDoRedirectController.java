package com.getac.gss.web;

import java.net.URI;

import javax.servlet.http.HttpServletRequest;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class LegacyDoRedirectController {

    @RequestMapping("/*.do")
    public ResponseEntity<Void> redirectLegacyDo(HttpServletRequest request) {
        String requestUri = request.getRequestURI();
        String contextPath = request.getContextPath();
        String appRelativePath = requestUri.substring(contextPath.length());

        String targetPath = appRelativePath.substring(0, appRelativePath.length() - 3);
        if (targetPath.isEmpty()) {
            targetPath = "/";
        }

        StringBuilder location = new StringBuilder(contextPath).append(targetPath);
        if (request.getQueryString() != null && !request.getQueryString().isEmpty()) {
            location.append('?').append(request.getQueryString());
        }

        HttpHeaders headers = new HttpHeaders();
        headers.setLocation(URI.create(location.toString()));
        return new ResponseEntity<>(headers, HttpStatus.PERMANENT_REDIRECT);
    }
}

