package com.example.TrafficIntelligenceApplication.controller;


import com.example.TrafficIntelligenceApplication.entity.Click;
import com.example.TrafficIntelligenceApplication.service.ClickService;
import jakarta.servlet.http.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.UUID;

@RestController
@RequestMapping("/track")
public class TrackingController {

    @Autowired
    private ClickService clickService;

    @GetMapping
    public void track(@RequestParam Long vid,
                      @RequestParam Long cid,
                      HttpServletRequest request,
                      HttpServletResponse response) throws IOException {

        String clickId = UUID.randomUUID().toString();

        Click click = new Click();
        click.setId(clickId);
        click.setVendorId(vid);
        click.setCampaignId(cid);
        click.setIpAddress(request.getRemoteAddr());
        click.setUserAgent(request.getHeader("User-Agent"));

        clickService.createClick(click);

        // Redirect to client landing page
        String redirectUrl = "https://example.com?clickId=" + clickId;

        response.sendRedirect(redirectUrl);
    }
}