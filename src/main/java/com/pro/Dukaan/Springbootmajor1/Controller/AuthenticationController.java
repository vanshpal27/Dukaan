package com.pro.Dukaan.Springbootmajor1.Controller;

import com.google.api.client.googleapis.auth.oauth2.GoogleIdTokenVerifier;
import com.google.api.client.http.apache.v2.ApacheHttpTransport;
import com.google.api.client.json.gson.GsonFactory;
import com.pro.Dukaan.Springbootmajor1.Dto.*;
import com.pro.Dukaan.Springbootmajor1.Entity.RefreshToken;
import com.pro.Dukaan.Springbootmajor1.Entity.User;
import com.pro.Dukaan.Springbootmajor1.Exception.BadRequestException;
import com.pro.Dukaan.Springbootmajor1.Exception.ResourceNotFound;
import com.pro.Dukaan.Springbootmajor1.Extra.Provider;
import com.pro.Dukaan.Springbootmajor1.Repositery.RefreshTokenRepo;
import com.pro.Dukaan.Springbootmajor1.Security.JwtHelper;
import com.pro.Dukaan.Springbootmajor1.Service.ServiceImplementation.RefreshTokenServiceImple;
import com.pro.Dukaan.Springbootmajor1.Service.ServiceImplementation.UserServiceImple;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.WebApplicationInitializer;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.List;

@RestController
@RequestMapping("/auth")
@SecurityRequirement(name = "bearerScheme")
@Tag(name = "AuthenticationController",description = "API's for authentication operation")
public class AuthenticationController {

    @Autowired
    private UserServiceImple userServiceImple;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtHelper jwtHelper;


    @Autowired
    private ModelMapper modelMapper;


    @Value("${app.google.clientId}")
    private String googleClientId;

    @Value("${google.password}")
    private String defaultPassword;


   @Autowired
   private RefreshTokenServiceImple  refreshTokenServiceImple;


    private void doAuthentication(String email, String password) {

        try {
            Authentication authentication = new UsernamePasswordAuthenticationToken(email, password);
            authenticationManager.authenticate(authentication);

        } catch (Exception e) {
            e.printStackTrace();
        }

    }


    @PostMapping("/generate-token")
    @Operation(summary = "Create Token",description = "API for creating token")
    public ResponseEntity<JwtResponse> loggIn(@RequestBody JwtRequest jwtRequest)
    {
        this.doAuthentication(jwtRequest.getEmail(),jwtRequest.getPassword());

         UserDetails user = userServiceImple.loadUserByUsername(jwtRequest.getEmail());
        String token = jwtHelper.generateToken(modelMapper.map(user,User.class));

RefreshTokenDto refreshTokenDto = refreshTokenServiceImple.create(jwtRequest.getEmail());

        JwtResponse jwtResponse = JwtResponse.builder().userDto(modelMapper.map(user, UserDto.class)).token(token).refreshTokenDto(refreshTokenDto).build();

        return ResponseEntity.ok(jwtResponse);

    }

    @PostMapping("/generate-fromRefreshToken")
    @Operation(summary = "Create refreshToken",description = "API for creating refreshToken")
    public  ResponseEntity<JwtResponse>  createRefresh(@RequestBody RefreshRequest refreshRequest)
    {

        RefreshTokenDto refreshToken = refreshTokenServiceImple.find(refreshRequest.getToken());
        String token1 = null;
        UserDto userDto = null;
        if(refreshTokenServiceImple.verify(refreshToken))
        {
            userDto =  refreshTokenServiceImple.user(refreshRequest.getToken());
            token1 = jwtHelper.generateToken(modelMapper.map(userDto,User.class));
            if(userDto ==null||token1 == null){
                throw new ResourceNotFound();
            }
        }
        JwtResponse jwtResponse = JwtResponse.builder().token(token1).refreshTokenDto(refreshToken).userDto(userDto).build();
        return  ResponseEntity.ok(jwtResponse);
    }



    @PostMapping("/generate-googleIdToken")
    @Operation(summary = "Create googleToken",description = "API for creating googleToken")
        public ResponseEntity<JwtResponse> googleLoggIn(@RequestBody GoogleIdToken googleIdToken) throws GeneralSecurityException, IOException {
            GoogleIdTokenVerifier verifier = new GoogleIdTokenVerifier.Builder(new ApacheHttpTransport(),new GsonFactory()).setAudience(List.of(googleClientId)).build();

            com.google.api.client.googleapis.auth.oauth2.GoogleIdToken googleIdToken1 = verifier.verify(googleIdToken.getIdToken());

            if(googleIdToken1!=null)
            {
                com.google.api.client.googleapis.auth.oauth2.GoogleIdToken.Payload payload = googleIdToken1.getPayload();
                String email = payload.getEmail();
                boolean emailVerified = Boolean.valueOf(payload.getEmailVerified());
                String name = (String) payload.get("name");
                String pictureUrl = (String) payload.get("picture");
                String locale = (String) payload.get("locale");
                String familyName = (String) payload.get("family_name");
                String givenName = (String) payload.get("given_name");

                System.out.println("name "+name);
                System.out.println("email "+ emailVerified);
                UserDto userDto = UserDto.builder().email(email).name(name).image(pictureUrl).password(defaultPassword).provider(Provider.Google).build();

                UserDto user = null;
                try {
                    System.out.println("This time is user loaded from the database");
                    user = userServiceImple.getByEmail(userDto.getEmail());
                    if (user.getProvider().equals(Provider.Google))
                    {

                    }
                    else {
                        throw new org.apache.coyote.BadRequestException("Hey user is already registered !! Try to login with registered e-mail and password");
                    }
                }
                catch (ResourceNotFound resourceNotFound)
                {
                    System.out.println("This time user is created ");
                    user = userServiceImple.create(userDto);
                }

                this.doAuthentication(userDto.getEmail(),userDto.getPassword());

              String token = jwtHelper.generateToken(modelMapper.map(user,UserDetails.class));

              JwtResponse jwtResponse = JwtResponse.builder().token(token).userDto(user).build();

              return ResponseEntity.ok(jwtResponse);



            }
            else {
                throw new BadRequestException("Invalid Token!!");
            }
        }

}
