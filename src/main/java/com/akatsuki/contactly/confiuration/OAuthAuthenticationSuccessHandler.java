package com.akatsuki.contactly.confiuration;

import com.akatsuki.contactly.entities.User;
import com.akatsuki.contactly.helpers.AppConstants;
import com.akatsuki.contactly.helpers.Provider;
import com.akatsuki.contactly.repository.UserRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.DefaultRedirectStrategy;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Component
@Slf4j
public class OAuthAuthenticationSuccessHandler implements AuthenticationSuccessHandler {

    @Autowired
    private UserRepository userRepository;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {

        OAuth2AuthenticationToken authentication1 = (OAuth2AuthenticationToken) authentication;
        String authorizedClientRegistrationId = authentication1.getAuthorizedClientRegistrationId();




        DefaultOAuth2User user = (DefaultOAuth2User) authentication.getPrincipal();



        User user1 = new User();


        String name = "";
        String email = "";
        String picture = "";

        if(authorizedClientRegistrationId.equalsIgnoreCase("google")){
            name = user.getAttributes().get("name").toString();
            picture = user.getAttributes().get("picture").toString();
            email = user.getAttributes().get("email").toString();


            user1.setProvider(Provider.GOOGLE);
            user1.setAbout("This Account is created using google");
            user1.setProviderId(user.getName());

        } else if(authorizedClientRegistrationId.equalsIgnoreCase("github")){
            name = user.getAttributes().get("login").toString();
            picture = user.getAttributes().get("avatar_url").toString();
            email = user.getAttributes().get("email") != null? user.getAttributes().get("email").toString() : user.getAttributes().get("login").toString()+"@gmail.com";


            user1.setProvider(Provider.GITHUB);
            user1.setAbout("This is login from github");
            user1.setProviderId(user.getName());

        }



        user1.setEmail(email);
        user1.setProfileName(name);
        user1.setProfilePic(picture);
        user1.setUserId(UUID.randomUUID().toString());
        user1.setRoleList(List.of(AppConstants.ROLE_USER));
        user1.setEmailVerified(true);

        User user2 = userRepository.findByEmail(email).orElse(null);
        log.info(String.valueOf(user2));
        if(user2 == null){
            userRepository.save(user1);
        }



        new DefaultRedirectStrategy().sendRedirect(request,response,"/user/dashboard");
    }
}
