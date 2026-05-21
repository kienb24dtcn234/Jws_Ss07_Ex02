package re.exam.service;

import org.springframework.stereotype.Service;

@Service
public class ProductService {

    public String addProduct(String name) {
        System.out.println("SERVICE: đang thêm sản phẩm " + name);
        // giả lập thêm thành công
        return "added: " + name;
    }
}
