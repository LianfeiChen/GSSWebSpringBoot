package com.getac.gss.web;

import org.junit.Before;
import org.junit.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

public class LegacyDoRedirectControllerTest {

    private MockMvc mockMvc;

    @Before
    public void setUp() {
        this.mockMvc = MockMvcBuilders.standaloneSetup(new LegacyDoRedirectController()).build();
    }

    @Test
    public void redirectsRootDoPathToPathWithoutExtension() throws Exception {
        this.mockMvc.perform(get("/m1200Action.do"))
                .andExpect(status().isPermanentRedirect())
                .andExpect(header().string("Location", "/m1200Action"));
    }

    @Test
    public void keepsQueryStringWhenRedirecting() throws Exception {
        this.mockMvc.perform(get("/m3340CreateRMAAction.do").queryParam("step", "2"))
                .andExpect(status().isPermanentRedirect())
                .andExpect(header().string("Location", "/m3340CreateRMAAction?step=2"));
    }
}


