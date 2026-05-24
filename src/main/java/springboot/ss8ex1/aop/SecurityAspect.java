package springboot.ss8ex1.aop;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    @Before("""
        execution(* *.service.*.deleteProduct(..))
        && args(id, username, role)
    """)
    public void checkAdmin(
            Long id,
            String username,
            String role
    ) {

        if (!role.equals("ADMIN")) {
            throw new SecurityException(
                    "Only ADMIN can delete product"
            );
        }
    }
}