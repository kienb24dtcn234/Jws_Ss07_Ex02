package re.exam.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    private String currentUserRole = "VIP"; // giả lập user hiện tại

    @Before("execution(* com.example.aopdemo.service.ProductService.add*(..))")
    public void verifyUser(JoinPoint joinPoint) {
        if (!"ADMIN".equals(currentUserRole)) {
            // ghi log
            System.out.println("!! TRUY CẬP BỊ TỪ CHỐI !! user không có quyền gọi "
                    + joinPoint.getSignature().toShortString());
            // QUAN TRỌNG: ném ngoại lệ để chặn luôn
            throw new RuntimeException("access denied: user không có quyền thực hiện hành động này");
            // hoặc: throw new AccessDeniedException("access denied");
        }
    }
}

