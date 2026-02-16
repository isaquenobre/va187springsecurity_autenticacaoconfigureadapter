package dio.dio_spring_security;

import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
//import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;

@Configuration
@EnableWebSecurity
@EnableGlobalMethodSecurity(prePostEnabled = true)
public class WebSecurityConfig extends WebSecurityConfigurerAdapter {

  @Override
  protected void configure(HttpSecurity http) throws Exception {
    http.authorizeRequests()
        .antMatchers("/").permitAll()// rota padrão. Permite tudo
        .antMatchers(HttpMethod.POST, "/login").permitAll()// rota de login e tambem só esta permitido requisições do
                                                           // tipo POST
        .antMatchers("/managers").hasAnyRole("MANAGERS")// para rota managers. Usuaro/perfil manager precisa estar
                                                        // logado e rota deve ser manager
        .antMatchers("/users").hasAnyRole("USERS", "MANAGERS")// para rota user vale a mesma coisa coisa, mas tambem
                                                              // esta habilitado para manager
        .anyRequest().authenticated().and().formLogin();
  }

  @Override
  protected void configure(AuthenticationManagerBuilder auth) throws Exception {
    auth.inMemoryAuthentication()
        .withUser("user")
        .password("{noop}user123")
        .roles("USERS")
        .and()
        .withUser("admin")
        .password("{noop}master123")
        .roles("MANAGERS");
  }
}
