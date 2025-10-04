package com.example.demo.config;

import com.example.demo.entity.UserInfo;
import com.example.demo.model.Customer;
import com.example.demo.repository.CustomerRepository;
import com.example.demo.repository.UserInfoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * Component để khởi tạo dữ liệu mẫu khi ứng dụng start
 */
@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private CustomerRepository customerRepository;
    
    @Autowired
    private UserInfoRepository userInfoRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Kiểm tra nếu database chưa có dữ liệu thì khởi tạo
        if (customerRepository.count() == 0) {
            initializeCustomers();
        }
        
        if (userInfoRepository.count() == 0) {
            initializeUsers();
        }
    }

    private void initializeCustomers() {
        Customer customer1 = Customer.builder()
                .code("001")
                .name("Nguyễn Tuấn Kiệt")
                .email("kiet@gmail.com")
                .build();

        Customer customer2 = Customer.builder()
                .code("002")
                .name("Tuấn Kiệt")
                .email("kiettn@gmail.com")
                .build();

        Customer customer3 = Customer.builder()
                .code("003")
                .name("Nguyễn Văn A")
                .email("vana@gmail.com")
                .build();

        customerRepository.save(customer1);
        customerRepository.save(customer2);
        customerRepository.save(customer3);

        System.out.println("✅ Đã khởi tạo " + customerRepository.count() + " customers mẫu");
    }
    
    private void initializeUsers() {
        // Tạo users với các role khác nhau theo cấu hình security mới
        UserInfo admin = new UserInfo(
                "admin",
                "admin@demo.com",
                passwordEncoder.encode("123"),
                "ADMIN"
        );

        UserInfo editor = new UserInfo(
                "editor",
                "editor@demo.com",
                passwordEncoder.encode("123"),
                "EDITOR"
        );

        UserInfo creator = new UserInfo(
                "creator",
                "creator@demo.com",
                passwordEncoder.encode("123"),
                "CREATOR"
        );

        UserInfo user = new UserInfo(
                "user",
                "user@demo.com",
                passwordEncoder.encode("123"),
                "USER"
        );

        UserInfo kiet = new UserInfo(
                "kiet",
                "kiet@demo.com",
                passwordEncoder.encode("123"),
                "ADMIN"
        );

        userInfoRepository.save(admin);
        userInfoRepository.save(editor);
        userInfoRepository.save(creator);
        userInfoRepository.save(user);
        userInfoRepository.save(kiet);

        System.out.println("✅ Đã khởi tạo " + userInfoRepository.count() + " users với roles: ADMIN, EDITOR, CREATOR, USER");
    }
}