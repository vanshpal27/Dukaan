import { Component } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { GoogleSigninButtonModule, SocialAuthService, SocialLoginModule } from '@abacritt/angularx-social-login';
import { HttpClient, HttpHeaders } from '@angular/common/http';


@Component({
  selector: 'app-root',
  standalone : true,
  imports: [RouterOutlet,SocialLoginModule,GoogleSigninButtonModule],

  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  user:any
  googleUrl ="http://localhost:8080/auth/generate-googleIdToken"

  protected title = 'social-login';

  constructor(private authService:SocialAuthService,private http:HttpClient)
  {
     this.authService.authState.subscribe((authData)=>
     {
    console.log("User logged in");
    console.log(authData);
    if(authData)
    {
      

      this.http.post(this.googleUrl,{idToken:authData.idToken}).subscribe((res)=>
      {
        console.log("Response from Backend");
        console.log(res);
        this.user = res;
      })
    }
     
     }
    )

  }
}
