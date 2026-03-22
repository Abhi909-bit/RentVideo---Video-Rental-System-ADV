import org.springframework.context.annotation.Bean;

@Bean
public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
}