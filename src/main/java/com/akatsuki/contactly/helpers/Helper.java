package com.akatsuki.contactly.helpers;

import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.stereotype.Service;

@Service
public class Helper {
    public String getEmail(Authentication authentication){


        if(authentication instanceof OAuth2AuthenticationToken){
            DefaultOAuth2User user = (DefaultOAuth2User) authentication.getPrincipal();
            String provider = ((OAuth2AuthenticationToken) authentication).getAuthorizedClientRegistrationId();
            if(provider.equalsIgnoreCase("google")){
                return user.getAttributes().get("email").toString();
            }else if(provider.equalsIgnoreCase("github")){
                return user.getAttributes().get("email") != null ? user.getAttributes().get("email").toString() : user.getAttributes().get("login").toString() + "@gmail.com";
            }
        } else{
            return authentication.getName();
        }
        return "";
    }
}
