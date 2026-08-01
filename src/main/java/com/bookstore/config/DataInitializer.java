package com.bookstore.config;

import com.bookstore.entity.Book;
import com.bookstore.entity.Category;
import com.bookstore.entity.Role;
import com.bookstore.entity.User;
import com.bookstore.repository.BookRepository;
import com.bookstore.repository.CategoryRepository;
import com.bookstore.repository.RoleRepository;
import com.bookstore.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final BookRepository bookRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(RoleRepository roleRepository,
                           UserRepository userRepository,
                           CategoryRepository categoryRepository,
                           BookRepository bookRepository,
                           PasswordEncoder passwordEncoder) {
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
        this.bookRepository = bookRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        // 1. Seed Roles
        Role userRole = roleRepository.findByName("ROLE_USER").orElseGet(() -> {
            Role role = new Role();
            role.setName("ROLE_USER");
            return roleRepository.save(role);
        });

        Role adminRole = roleRepository.findByName("ROLE_ADMIN").orElseGet(() -> {
            Role role = new Role();
            role.setName("ROLE_ADMIN");
            return roleRepository.save(role);
        });

        // 2. Seed Admin User
        if (!userRepository.existsByEmail("admin@bookstore.com")) {
            User admin = new User();
            admin.setFirstName("Admin");
            admin.setLastName("User");
            admin.setEmail("admin@bookstore.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setPhone("9876543210");
            admin.setAddress("Plot 42, Silicon Valley Tech Park, Bengaluru, Karnataka - 560001");
            admin.setRoles(Set.of(adminRole, userRole));
            userRepository.save(admin);
        }

        // Seed Regular User
        if (!userRepository.existsByEmail("user@bookstore.com")) {
            User user = new User();
            user.setFirstName("John");
            user.setLastName("Doe");
            user.setEmail("user@bookstore.com");
            user.setPassword(passwordEncoder.encode("user123"));
            user.setPhone("9123456789");
            user.setAddress("Flat 101, Sunshine Heights, Mumbai, Maharashtra - 400001");
            user.setRoles(Set.of(userRole));
            userRepository.save(user);
        }

        // 3. Seed Categories (20 Categories)
        Map<String, Category> categories = new HashMap<>();
        String[][] categoryDefs = {
            {"Programming", "Books on coding, languages, syntax, software design patterns, and programming paradigms."},
            {"Computer Science", "Fundamental theories, algorithms, data structures, and foundational computing principles."},
            {"Data Science", "Data analysis, statistics, data visualization, big data processing, and machine learning pipeline."},
            {"Artificial Intelligence", "Neural networks, deep learning, natural language processing, computer vision, and robotics."},
            {"Cyber Security", "Information security, ethical hacking, network defense, cryptography, and penetration testing."},
            {"Web Development", "Frontend and backend web software development, frameworks, APIs, and modern web architecture."},
            {"Mobile Development", "iOS, Android, cross-platform mobile development using React Native, Flutter, and Swift."},
            {"Database", "Relational SQL databases, NoSQL systems, query optimization, database design, and architecture."},
            {"Cloud Computing", "AWS, Azure, Google Cloud, microservices, serverless computing, and cloud deployment strategies."},
            {"Networking", "Computer networking, protocols, routing, switching, infrastructure, and telecommunications."},
            {"Fiction", "Imaginative literature, novels, mystery, fantasy, science fiction, and compelling storytelling."},
            {"Non-Fiction", "Factual books covering real events, essay collections, sociology, philosophy, and real-world issues."},
            {"Biography", "Life stories, memoirs, autobiographies, and personal histories of prominent global figures."},
            {"Business", "Management strategies, corporate leadership, entrepreneurship, organizational growth, and startups."},
            {"Finance", "Personal finance, investment strategies, stock markets, wealth accumulation, and global economics."},
            {"Self Help", "Personal growth, habit building, motivation, mindfulness, time management, and emotional well-being."},
            {"History", "Historical events, ancient civilizations, world wars, cultural history, and geopolitical evolutions."},
            {"Science", "Physics, chemistry, astronomy, biology, environmental sciences, and scientific breakthroughs."},
            {"Education", "Pedagogy, academic guides, competitive exam preparation, test prep, and educational methodology."},
            {"Children's Books", "Engaging stories, colorful illustration books, early learning, and fun moral stories for kids."}
        };

        for (String[] def : categoryDefs) {
            String catName = def[0];
            String catDesc = def[1];
            Category cat = categoryRepository.findAll().stream()
                    .filter(c -> c.getName().equalsIgnoreCase(catName))
                    .findFirst()
                    .orElseGet(() -> {
                        Category newCat = new Category();
                        newCat.setName(catName);
                        newCat.setDescription(catDesc);
                        return categoryRepository.save(newCat);
                    });
            categories.put(catName, cat);
        }

        // 4. Seed 100 Sample Books in Indian Rupees (₹) with Cover Images if empty
        if (bookRepository.count() == 0) {
            createBook("Mastering Java 21 & Beyond", "Dr. Rajesh Kumar", 
                "'Mastering Java 21 & Beyond' authored by Dr. Rajesh Kumar provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Pearson Education, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in programming, this publication offers an enriching experience.", 
                772.44, "9788112517052", 56, categories.get("Programming"), "https://images.unsplash.com/photo-1555066931-4365d14bab8c?auto=format&fit=crop&w=400&q=80");

            createBook("Clean Architecture in Practice", "Sanjay Nambiar", 
                "'Clean Architecture in Practice' authored by Sanjay Nambiar provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Bloomsbury Publishing, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in programming, this publication offers an enriching experience.", 
                976.11, "9788176653749", 69, categories.get("Programming"), "https://images.unsplash.com/photo-1555066931-4365d14bab8c?auto=format&fit=crop&w=400&q=80");

            createBook("Python Programming Demystified", "Anita Roy", 
                "'Python Programming Demystified' authored by Anita Roy provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Springer, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in programming, this publication offers an enriching experience.", 
                625.58, "9788146796086", 76, categories.get("Programming"), "https://images.unsplash.com/photo-1555066931-4365d14bab8c?auto=format&fit=crop&w=400&q=80");

            createBook("C++ Systems Programming", "Vikramaditya Rao", 
                "'C++ Systems Programming' authored by Vikramaditya Rao provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Packt Publishing, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in programming, this publication offers an enriching experience.", 
                1444.99, "9788177578876", 146, categories.get("Programming"), "https://images.unsplash.com/photo-1555066931-4365d14bab8c?auto=format&fit=crop&w=400&q=80");

            createBook("Rust for Scalable Backend Systems", "Siddharth Sen", 
                "'Rust for Scalable Backend Systems' authored by Siddharth Sen provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Scholastic India, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in programming, this publication offers an enriching experience.", 
                431.98, "9788159172920", 137, categories.get("Programming"), "https://images.unsplash.com/photo-1555066931-4365d14bab8c?auto=format&fit=crop&w=400&q=80");

            createBook("Algorithms and Data Structures in C", "Prof. R. C. Agrawal", 
                "'Algorithms and Data Structures in C' authored by Prof. R. C. Agrawal provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Manning Publications, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in computer science, this publication offers an enriching experience.", 
                417.62, "9788134482594", 79, categories.get("Computer Science"), "https://images.unsplash.com/photo-1517694712202-14dd9538aa97?auto=format&fit=crop&w=400&q=80");

            createBook("Operating Systems Architecture", "Karan Malhotra", 
                "'Operating Systems Architecture' authored by Karan Malhotra provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by HarperCollins, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in computer science, this publication offers an enriching experience.", 
                1308.98, "9788118261567", 32, categories.get("Computer Science"), "https://images.unsplash.com/photo-1517694712202-14dd9538aa97?auto=format&fit=crop&w=400&q=80");

            createBook("Theory of Computation Simplified", "Devendra Joshi", 
                "'Theory of Computation Simplified' authored by Devendra Joshi provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Bloomsbury Publishing, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in computer science, this publication offers an enriching experience.", 
                363.85, "9788143217515", 47, categories.get("Computer Science"), "https://images.unsplash.com/photo-1517694712202-14dd9538aa97?auto=format&fit=crop&w=400&q=80");

            createBook("Computer System Performance Analysis", "Nikhil Pillai", 
                "'Computer System Performance Analysis' authored by Nikhil Pillai provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by McGraw Hill, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in computer science, this publication offers an enriching experience.", 
                1229.9, "9788110919915", 137, categories.get("Computer Science"), "https://images.unsplash.com/photo-1517694712202-14dd9538aa97?auto=format&fit=crop&w=400&q=80");

            createBook("Compilers: Principles and Optimization", "Dr. Smita Deshmukh", 
                "'Compilers: Principles and Optimization' authored by Dr. Smita Deshmukh provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Packt Publishing, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in computer science, this publication offers an enriching experience.", 
                918.42, "9788139191760", 58, categories.get("Computer Science"), "https://images.unsplash.com/photo-1517694712202-14dd9538aa97?auto=format&fit=crop&w=400&q=80");

            createBook("Hands-On Data Analysis with Python", "Meera Sundaram", 
                "'Hands-On Data Analysis with Python' authored by Meera Sundaram provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Manning Publications, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in data science, this publication offers an enriching experience.", 
                1380.7, "9788198323921", 18, categories.get("Data Science"), "https://images.unsplash.com/photo-1551288049-bebda4e38f71?auto=format&fit=crop&w=400&q=80");

            createBook("Practical Machine Learning Pipelines", "Dr. Arjun Mehta", 
                "'Practical Machine Learning Pipelines' authored by Dr. Arjun Mehta provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Penguin Random House, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in data science, this publication offers an enriching experience.", 
                956.48, "9788132574748", 24, categories.get("Data Science"), "https://images.unsplash.com/photo-1551288049-bebda4e38f71?auto=format&fit=crop&w=400&q=80");

            createBook("Feature Engineering & Selection", "Tanvi Bhatia", 
                "'Feature Engineering & Selection' authored by Tanvi Bhatia provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Scholastic India, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in data science, this publication offers an enriching experience.", 
                949.05, "9788140854313", 37, categories.get("Data Science"), "https://images.unsplash.com/photo-1551288049-bebda4e38f71?auto=format&fit=crop&w=400&q=80");

            createBook("Big Data Processing with Apache Spark", "Sameer Verma", 
                "'Big Data Processing with Apache Spark' authored by Sameer Verma provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Packt Publishing, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in data science, this publication offers an enriching experience.", 
                1516.6, "9788193608576", 112, categories.get("Data Science"), "https://images.unsplash.com/photo-1551288049-bebda4e38f71?auto=format&fit=crop&w=400&q=80");

            createBook("Applied Statistics for Data Scientists", "Pradeep Kulkarni", 
                "'Applied Statistics for Data Scientists' authored by Pradeep Kulkarni provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Springer, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in data science, this publication offers an enriching experience.", 
                1851.94, "9788134647426", 54, categories.get("Data Science"), "https://images.unsplash.com/photo-1551288049-bebda4e38f71?auto=format&fit=crop&w=400&q=80");

            createBook("Deep Learning Architectures & PyTorch", "Dr. Alok Nath", 
                "'Deep Learning Architectures & PyTorch' authored by Dr. Alok Nath provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Scholastic India, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in artificial intelligence, this publication offers an enriching experience.", 
                1225.07, "9788118386424", 52, categories.get("Artificial Intelligence"), "https://images.unsplash.com/photo-1677442136019-21780efad99a?auto=format&fit=crop&w=400&q=80");

            createBook("Natural Language Processing with Transformers", "Kavya Seshadri", 
                "'Natural Language Processing with Transformers' authored by Kavya Seshadri provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by HarperCollins, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in artificial intelligence, this publication offers an enriching experience.", 
                365.94, "9788190012600", 121, categories.get("Artificial Intelligence"), "https://images.unsplash.com/photo-1677442136019-21780efad99a?auto=format&fit=crop&w=400&q=80");

            createBook("Generative AI Systems & Prompting", "Rahul Saxena", 
                "'Generative AI Systems & Prompting' authored by Rahul Saxena provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Scholastic India, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in artificial intelligence, this publication offers an enriching experience.", 
                1204.67, "9788113621327", 84, categories.get("Artificial Intelligence"), "https://images.unsplash.com/photo-1677442136019-21780efad99a?auto=format&fit=crop&w=400&q=80");

            createBook("Reinforcement Learning in Action", "Dr. Preeti Iyer", 
                "'Reinforcement Learning in Action' authored by Dr. Preeti Iyer provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Springer, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in artificial intelligence, this publication offers an enriching experience.", 
                1142.33, "9788111129966", 113, categories.get("Artificial Intelligence"), "https://images.unsplash.com/photo-1677442136019-21780efad99a?auto=format&fit=crop&w=400&q=80");

            createBook("Computer Vision & Neural Networks", "Varun Kapoor", 
                "'Computer Vision & Neural Networks' authored by Varun Kapoor provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by HarperCollins, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in artificial intelligence, this publication offers an enriching experience.", 
                875.77, "9788163424372", 28, categories.get("Artificial Intelligence"), "https://images.unsplash.com/photo-1677442136019-21780efad99a?auto=format&fit=crop&w=400&q=80");

            createBook("Ethical Hacking and Penetration Testing", "Abhinav Bhasin", 
                "'Ethical Hacking and Penetration Testing' authored by Abhinav Bhasin provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Rupa Publications, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in cyber security, this publication offers an enriching experience.", 
                705.74, "9788129651699", 11, categories.get("Cyber Security"), "https://images.unsplash.com/photo-1563986768609-322da13575f3?auto=format&fit=crop&w=400&q=80");

            createBook("Network Security Principles", "Rohan Chawla", 
                "'Network Security Principles' authored by Rohan Chawla provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Manning Publications, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in cyber security, this publication offers an enriching experience.", 
                1077.43, "9788170716492", 43, categories.get("Cyber Security"), "https://images.unsplash.com/photo-1563986768609-322da13575f3?auto=format&fit=crop&w=400&q=80");

            createBook("Modern Cryptography Fundamentals", "Dr. Swati Ghosh", 
                "'Modern Cryptography Fundamentals' authored by Dr. Swati Ghosh provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by O'Reilly Media, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in cyber security, this publication offers an enriching experience.", 
                1420.34, "9788160116749", 110, categories.get("Cyber Security"), "https://images.unsplash.com/photo-1563986768609-322da13575f3?auto=format&fit=crop&w=400&q=80");

            createBook("Cloud Cyber Security & Defense", "Tushar Singhal", 
                "'Cloud Cyber Security & Defense' authored by Tushar Singhal provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Bloomsbury Publishing, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in cyber security, this publication offers an enriching experience.", 
                1163.79, "9788198974764", 59, categories.get("Cyber Security"), "https://images.unsplash.com/photo-1563986768609-322da13575f3?auto=format&fit=crop&w=400&q=80");

            createBook("Incident Response and Digital Forensics", "Deepak Nair", 
                "'Incident Response and Digital Forensics' authored by Deepak Nair provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Scholastic India, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in cyber security, this publication offers an enriching experience.", 
                492.52, "9788198073309", 150, categories.get("Cyber Security"), "https://images.unsplash.com/photo-1563986768609-322da13575f3?auto=format&fit=crop&w=400&q=80");

            createBook("Full-Stack React and Spring Boot", "Sanjay Sharma", 
                "'Full-Stack React and Spring Boot' authored by Sanjay Sharma provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Bloomsbury Publishing, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in web development, this publication offers an enriching experience.", 
                240.18, "9788125701438", 150, categories.get("Web Development"), "https://images.unsplash.com/photo-1507238691740-187a5b1d37b8?auto=format&fit=crop&w=400&q=80");

            createBook("Modern Frontend Engineering with Next.js", "Pooja Hegde", 
                "'Modern Frontend Engineering with Next.js' authored by Pooja Hegde provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Wiley, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in web development, this publication offers an enriching experience.", 
                668.51, "9788170478669", 146, categories.get("Web Development"), "https://images.unsplash.com/photo-1507238691740-187a5b1d37b8?auto=format&fit=crop&w=400&q=80");

            createBook("Building RESTful APIs with Node.js", "Amitabh Das", 
                "'Building RESTful APIs with Node.js' authored by Amitabh Das provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Pearson Education, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in web development, this publication offers an enriching experience.", 
                1082.37, "9788124631188", 149, categories.get("Web Development"), "https://images.unsplash.com/photo-1507238691740-187a5b1d37b8?auto=format&fit=crop&w=400&q=80");

            createBook("Mastering CSS Architecture & Tailwind", "Sneha Merchant", 
                "'Mastering CSS Architecture & Tailwind' authored by Sneha Merchant provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Jaico Publishing House, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in web development, this publication offers an enriching experience.", 
                1203.72, "9788122458113", 136, categories.get("Web Development"), "https://images.unsplash.com/photo-1507238691740-187a5b1d37b8?auto=format&fit=crop&w=400&q=80");

            createBook("Scalable Microservices with Go", "Rakesh Merchant", 
                "'Scalable Microservices with Go' authored by Rakesh Merchant provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Scholastic India, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in web development, this publication offers an enriching experience.", 
                860.9, "9788193070277", 18, categories.get("Web Development"), "https://images.unsplash.com/photo-1507238691740-187a5b1d37b8?auto=format&fit=crop&w=400&q=80");

            createBook("Flutter & Dart Cross-Platform Apps", "Anand Raj", 
                "'Flutter & Dart Cross-Platform Apps' authored by Anand Raj provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by HarperCollins, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in mobile development, this publication offers an enriching experience.", 
                1593.77, "9788139969384", 59, categories.get("Mobile Development"), "https://images.unsplash.com/photo-1512941937669-90a1b58e7e9c?auto=format&fit=crop&w=400&q=80");

            createBook("Android App Development with Kotlin", "Sunil Dutt", 
                "'Android App Development with Kotlin' authored by Sunil Dutt provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Pearson Education, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in mobile development, this publication offers an enriching experience.", 
                1365.11, "9788185620763", 91, categories.get("Mobile Development"), "https://images.unsplash.com/photo-1512941937669-90a1b58e7e9c?auto=format&fit=crop&w=400&q=80");

            createBook("iOS App Development with Swift 5", "Ria Mukherjee", 
                "'iOS App Development with Swift 5' authored by Ria Mukherjee provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Scholastic India, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in mobile development, this publication offers an enriching experience.", 
                1214.03, "9788175309378", 113, categories.get("Mobile Development"), "https://images.unsplash.com/photo-1512941937669-90a1b58e7e9c?auto=format&fit=crop&w=400&q=80");

            createBook("React Native Mobile Architecture", "Pravin Godbole", 
                "'React Native Mobile Architecture' authored by Pravin Godbole provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Pearson Education, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in mobile development, this publication offers an enriching experience.", 
                1001.75, "9788131231682", 65, categories.get("Mobile Development"), "https://images.unsplash.com/photo-1512941937669-90a1b58e7e9c?auto=format&fit=crop&w=400&q=80");

            createBook("Mobile App UI/UX Principles", "Divya Menon", 
                "'Mobile App UI/UX Principles' authored by Divya Menon provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Springer, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in mobile development, this publication offers an enriching experience.", 
                1718.56, "9788189981525", 108, categories.get("Mobile Development"), "https://images.unsplash.com/photo-1512941937669-90a1b58e7e9c?auto=format&fit=crop&w=400&q=80");

            createBook("Advanced SQL Query Optimization", "Harish Chandra", 
                "'Advanced SQL Query Optimization' authored by Harish Chandra provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Scholastic India, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in database, this publication offers an enriching experience.", 
                1360.56, "9788127841365", 100, categories.get("Database"), "https://images.unsplash.com/photo-1544383835-bda2bc66a55d?auto=format&fit=crop&w=400&q=80");

            createBook("PostgreSQL Internals and Administration", "Rameshwar Prasad", 
                "'PostgreSQL Internals and Administration' authored by Rameshwar Prasad provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Scholastic India, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in database, this publication offers an enriching experience.", 
                697.82, "9788183916861", 147, categories.get("Database"), "https://images.unsplash.com/photo-1544383835-bda2bc66a55d?auto=format&fit=crop&w=400&q=80");

            createBook("NoSQL Databases and MongoDB Solutions", "Shilpa Mittal", 
                "'NoSQL Databases and MongoDB Solutions' authored by Shilpa Mittal provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Jaico Publishing House, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in database, this publication offers an enriching experience.", 
                1536.5, "9788178726221", 26, categories.get("Database"), "https://images.unsplash.com/photo-1544383835-bda2bc66a55d?auto=format&fit=crop&w=400&q=80");

            createBook("Database Systems Architecture", "Prof. A. K. Sharma", 
                "'Database Systems Architecture' authored by Prof. A. K. Sharma provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Packt Publishing, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in database, this publication offers an enriching experience.", 
                1655.33, "9788117167749", 105, categories.get("Database"), "https://images.unsplash.com/photo-1544383835-bda2bc66a55d?auto=format&fit=crop&w=400&q=80");

            createBook("Distributed Database Engineering", "Naveen Choudhary", 
                "'Distributed Database Engineering' authored by Naveen Choudhary provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Manning Publications, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in database, this publication offers an enriching experience.", 
                1459.72, "9788127976593", 136, categories.get("Database"), "https://images.unsplash.com/photo-1544383835-bda2bc66a55d?auto=format&fit=crop&w=400&q=80");

            createBook("AWS Certified Solutions Architect Guide", "Venkatesh Rao", 
                "'AWS Certified Solutions Architect Guide' authored by Venkatesh Rao provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Penguin Random House, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in cloud computing, this publication offers an enriching experience.", 
                258.8, "9788168907869", 99, categories.get("Cloud Computing"), "https://images.unsplash.com/photo-1451187580459-43490279c0fa?auto=format&fit=crop&w=400&q=80");

            createBook("Kubernetes and Docker Containerization", "Gautam Adani", 
                "'Kubernetes and Docker Containerization' authored by Gautam Adani provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Penguin Random House, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in cloud computing, this publication offers an enriching experience.", 
                753.44, "9788165330581", 146, categories.get("Cloud Computing"), "https://images.unsplash.com/photo-1451187580459-43490279c0fa?auto=format&fit=crop&w=400&q=80");

            createBook("Azure Cloud Solutions in Practice", "Monika Shah", 
                "'Azure Cloud Solutions in Practice' authored by Monika Shah provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Scholastic India, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in cloud computing, this publication offers an enriching experience.", 
                676.25, "9788119744221", 115, categories.get("Cloud Computing"), "https://images.unsplash.com/photo-1451187580459-43490279c0fa?auto=format&fit=crop&w=400&q=80");

            createBook("Serverless Microservices Architecture", "Karthik Raja", 
                "'Serverless Microservices Architecture' authored by Karthik Raja provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by HarperCollins, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in cloud computing, this publication offers an enriching experience.", 
                242.3, "9788158202136", 139, categories.get("Cloud Computing"), "https://images.unsplash.com/photo-1451187580459-43490279c0fa?auto=format&fit=crop&w=400&q=80");

            createBook("Google Cloud Platform Engineering", "Archana Murthy", 
                "'Google Cloud Platform Engineering' authored by Archana Murthy provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Rupa Publications, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in cloud computing, this publication offers an enriching experience.", 
                1018.61, "9788119680374", 107, categories.get("Cloud Computing"), "https://images.unsplash.com/photo-1451187580459-43490279c0fa?auto=format&fit=crop&w=400&q=80");

            createBook("Computer Networks and Protocols", "Dr. S. K. Jain", 
                "'Computer Networks and Protocols' authored by Dr. S. K. Jain provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Wiley, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in networking, this publication offers an enriching experience.", 
                419.47, "9788136057861", 10, categories.get("Networking"), "https://images.unsplash.com/photo-1544197150-b99a580bb7a8?auto=format&fit=crop&w=400&q=80");

            createBook("TCP/IP Illustrated & IPv6 Transition", "Manish Pandey", 
                "'TCP/IP Illustrated & IPv6 Transition' authored by Manish Pandey provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Rupa Publications, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in networking, this publication offers an enriching experience.", 
                966.62, "9788182111151", 118, categories.get("Networking"), "https://images.unsplash.com/photo-1544197150-b99a580bb7a8?auto=format&fit=crop&w=400&q=80");

            createBook("Network Routing and Switching Guide", "Rajeshwari Iyer", 
                "'Network Routing and Switching Guide' authored by Rajeshwari Iyer provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Penguin Random House, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in networking, this publication offers an enriching experience.", 
                1584.83, "9788196765752", 70, categories.get("Networking"), "https://images.unsplash.com/photo-1544197150-b99a580bb7a8?auto=format&fit=crop&w=400&q=80");

            createBook("Wireless Sensor Networks", "Bhaskar Roy", 
                "'Wireless Sensor Networks' authored by Bhaskar Roy provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Packt Publishing, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in networking, this publication offers an enriching experience.", 
                992.34, "9788114413184", 21, categories.get("Networking"), "https://images.unsplash.com/photo-1544197150-b99a580bb7a8?auto=format&fit=crop&w=400&q=80");

            createBook("Software Defined Networking Essentials", "Umesh Trivedi", 
                "'Software Defined Networking Essentials' authored by Umesh Trivedi provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Scholastic India, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in networking, this publication offers an enriching experience.", 
                627.66, "9788165948295", 100, categories.get("Networking"), "https://images.unsplash.com/photo-1544197150-b99a580bb7a8?auto=format&fit=crop&w=400&q=80");

            createBook("The Whispering Banyan Tree", "Ananya Roy", 
                "'The Whispering Banyan Tree' authored by Ananya Roy provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by HarperCollins, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in fiction, this publication offers an enriching experience.", 
                627.3, "9788192828043", 66, categories.get("Fiction"), "https://images.unsplash.com/photo-1476275466078-4007374efbbe?auto=format&fit=crop&w=400&q=80");

            createBook("Shadows Over the Western Ghats", "Vikram Chandra", 
                "'Shadows Over the Western Ghats' authored by Vikram Chandra provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Bloomsbury Publishing, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in fiction, this publication offers an enriching experience.", 
                191.01, "9788184749259", 59, categories.get("Fiction"), "https://images.unsplash.com/photo-1476275466078-4007374efbbe?auto=format&fit=crop&w=400&q=80");

            createBook("Echoes of the Monsoon", "Sudha Murty", 
                "'Echoes of the Monsoon' authored by Sudha Murty provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Rupa Publications, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in fiction, this publication offers an enriching experience.", 
                699.57, "9788145071397", 85, categories.get("Fiction"), "https://images.unsplash.com/photo-1476275466078-4007374efbbe?auto=format&fit=crop&w=400&q=80");

            createBook("The Lost Kingdom of Kalinga", "Amish Tripathi", 
                "'The Lost Kingdom of Kalinga' authored by Amish Tripathi provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Wiley, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in fiction, this publication offers an enriching experience.", 
                1023.47, "9788139188549", 73, categories.get("Fiction"), "https://images.unsplash.com/photo-1476275466078-4007374efbbe?auto=format&fit=crop&w=400&q=80");

            createBook("Midnight in Old Delhi", "Ravinder Singh", 
                "'Midnight in Old Delhi' authored by Ravinder Singh provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Springer, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in fiction, this publication offers an enriching experience.", 
                956.79, "9788166287956", 95, categories.get("Fiction"), "https://images.unsplash.com/photo-1476275466078-4007374efbbe?auto=format&fit=crop&w=400&q=80");

            createBook("India Unbound: Modern Economic Journey", "Gurcharan Das", 
                "'India Unbound: Modern Economic Journey' authored by Gurcharan Das provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Pearson Education, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in non-fiction, this publication offers an enriching experience.", 
                690.45, "9788159771251", 74, categories.get("Non-Fiction"), "https://images.unsplash.com/photo-1457369804613-52c61a468e7d?auto=format&fit=crop&w=400&q=80");

            createBook("The Tech Revolution of India", "Nandan Nilekani", 
                "'The Tech Revolution of India' authored by Nandan Nilekani provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Bloomsbury Publishing, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in non-fiction, this publication offers an enriching experience.", 
                540.86, "9788157019304", 26, categories.get("Non-Fiction"), "https://images.unsplash.com/photo-1457369804613-52c61a468e7d?auto=format&fit=crop&w=400&q=80");

            createBook("Understanding Modern Global Geopolitics", "Shashi Tharoor", 
                "'Understanding Modern Global Geopolitics' authored by Shashi Tharoor provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by McGraw Hill, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in non-fiction, this publication offers an enriching experience.", 
                1370.48, "9788122774651", 47, categories.get("Non-Fiction"), "https://images.unsplash.com/photo-1457369804613-52c61a468e7d?auto=format&fit=crop&w=400&q=80");

            createBook("Voices from the Silent Valleys", "Ramachandra Guha", 
                "'Voices from the Silent Valleys' authored by Ramachandra Guha provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Springer, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in non-fiction, this publication offers an enriching experience.", 
                1701.64, "9788153185651", 89, categories.get("Non-Fiction"), "https://images.unsplash.com/photo-1457369804613-52c61a468e7d?auto=format&fit=crop&w=400&q=80");

            createBook("The Future of Indian Healthcare", "Dr. Devi Shetty", 
                "'The Future of Indian Healthcare' authored by Dr. Devi Shetty provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Rupa Publications, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in non-fiction, this publication offers an enriching experience.", 
                300.9, "9788134184370", 63, categories.get("Non-Fiction"), "https://images.unsplash.com/photo-1457369804613-52c61a468e7d?auto=format&fit=crop&w=400&q=80");

            createBook("Wings of Fire: An Inspirational Life", "Dr. A.P.J. Abdul Kalam", 
                "'Wings of Fire: An Inspirational Life' authored by Dr. A.P.J. Abdul Kalam provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Bloomsbury Publishing, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in biography, this publication offers an enriching experience.", 
                716.99, "9788118437380", 45, categories.get("Biography"), "https://images.unsplash.com/photo-1544716278-ca5e3f4abd8c?auto=format&fit=crop&w=400&q=80");

            createBook("Beyond the Horizon: The Life of JRD Tata", "R. M. Lala", 
                "'Beyond the Horizon: The Life of JRD Tata' authored by R. M. Lala provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by O'Reilly Media, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in biography, this publication offers an enriching experience.", 
                490.38, "9788165583501", 77, categories.get("Biography"), "https://images.unsplash.com/photo-1544716278-ca5e3f4abd8c?auto=format&fit=crop&w=400&q=80");

            createBook("The Champion's Journey: Sachin Tendulkar", "Boria Majumdar", 
                "'The Champion's Journey: Sachin Tendulkar' authored by Boria Majumdar provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Wiley, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in biography, this publication offers an enriching experience.", 
                372.67, "9788190200830", 92, categories.get("Biography"), "https://images.unsplash.com/photo-1544716278-ca5e3f4abd8c?auto=format&fit=crop&w=400&q=80");

            createBook("Architect of Modern India: Vallabhbhai Patel", "Rajmohan Gandhi", 
                "'Architect of Modern India: Vallabhbhai Patel' authored by Rajmohan Gandhi provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Bloomsbury Publishing, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in biography, this publication offers an enriching experience.", 
                1445.69, "9788153740760", 73, categories.get("Biography"), "https://images.unsplash.com/photo-1544716278-ca5e3f4abd8c?auto=format&fit=crop&w=400&q=80");

            createBook("Empress of Music: M.S. Subbulakshmi", "T. J. S. George", 
                "'Empress of Music: M.S. Subbulakshmi' authored by T. J. S. George provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Springer, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in biography, this publication offers an enriching experience.", 
                990.5, "9788169261453", 61, categories.get("Biography"), "https://images.unsplash.com/photo-1544716278-ca5e3f4abd8c?auto=format&fit=crop&w=400&q=80");

            createBook("Startup India: Building Billion-Dollar Companies", "Upgrad Founders", 
                "'Startup India: Building Billion-Dollar Companies' authored by Upgrad Founders provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Scholastic India, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in business, this publication offers an enriching experience.", 
                1027.07, "9788173703838", 86, categories.get("Business"), "https://images.unsplash.com/photo-1486406146926-c627a92ad1ab?auto=format&fit=crop&w=400&q=80");

            createBook("The Art of Modern Corporate Leadership", "Vineet Nayar", 
                "'The Art of Modern Corporate Leadership' authored by Vineet Nayar provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by McGraw Hill, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in business, this publication offers an enriching experience.", 
                1119.23, "9788190153843", 10, categories.get("Business"), "https://images.unsplash.com/photo-1486406146926-c627a92ad1ab?auto=format&fit=crop&w=400&q=80");

            createBook("Customer Experience Excellence", "Rama Bijapurkar", 
                "'Customer Experience Excellence' authored by Rama Bijapurkar provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Scholastic India, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in business, this publication offers an enriching experience.", 
                571.93, "9788157003918", 78, categories.get("Business"), "https://images.unsplash.com/photo-1486406146926-c627a92ad1ab?auto=format&fit=crop&w=400&q=80");

            createBook("Agile Product Management in Practice", "Saurabh Mukherjea", 
                "'Agile Product Management in Practice' authored by Saurabh Mukherjea provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Pearson Education, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in business, this publication offers an enriching experience.", 
                1514.25, "9788179416298", 141, categories.get("Business"), "https://images.unsplash.com/photo-1486406146926-c627a92ad1ab?auto=format&fit=crop&w=400&q=80");

            createBook("Scaling Indian Enterprises", "Radhakishan Damani", 
                "'Scaling Indian Enterprises' authored by Radhakishan Damani provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Wiley, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in business, this publication offers an enriching experience.", 
                306.76, "9788172649397", 49, categories.get("Business"), "https://images.unsplash.com/photo-1486406146926-c627a92ad1ab?auto=format&fit=crop&w=400&q=80");

            createBook("Investing in Indian Stock Markets", "Basant Maheshwari", 
                "'Investing in Indian Stock Markets' authored by Basant Maheshwari provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Bloomsbury Publishing, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in finance, this publication offers an enriching experience.", 
                435.89, "9788154618254", 145, categories.get("Finance"), "https://images.unsplash.com/photo-1611974789855-9c2a0a7236a3?auto=format&fit=crop&w=400&q=80");

            createBook("Personal Wealth Building Handbook", "Monika Halan", 
                "'Personal Wealth Building Handbook' authored by Monika Halan provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Springer, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in finance, this publication offers an enriching experience.", 
                1009.24, "9788153278040", 85, categories.get("Finance"), "https://images.unsplash.com/photo-1611974789855-9c2a0a7236a3?auto=format&fit=crop&w=400&q=80");

            createBook("Financial Freedom at 40", "PV Subramanyam", 
                "'Financial Freedom at 40' authored by PV Subramanyam provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Packt Publishing, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in finance, this publication offers an enriching experience.", 
                256.56, "9788154601279", 131, categories.get("Finance"), "https://images.unsplash.com/photo-1611974789855-9c2a0a7236a3?auto=format&fit=crop&w=400&q=80");

            createBook("Mutual Funds & Wealth Generation", "Nilesh Shah", 
                "'Mutual Funds & Wealth Generation' authored by Nilesh Shah provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Jaico Publishing House, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in finance, this publication offers an enriching experience.", 
                1286.61, "9788167121820", 21, categories.get("Finance"), "https://images.unsplash.com/photo-1611974789855-9c2a0a7236a3?auto=format&fit=crop&w=400&q=80");

            createBook("Understanding GST and Corporate Taxes", "CA Girish Ahuja", 
                "'Understanding GST and Corporate Taxes' authored by CA Girish Ahuja provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Scholastic India, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in finance, this publication offers an enriching experience.", 
                894.6, "9788196633027", 94, categories.get("Finance"), "https://images.unsplash.com/photo-1611974789855-9c2a0a7236a3?auto=format&fit=crop&w=400&q=80");

            createBook("The Mindful Student Handbook", "Gaur Gopal Das", 
                "'The Mindful Student Handbook' authored by Gaur Gopal Das provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by McGraw Hill, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in self help, this publication offers an enriching experience.", 
                641.01, "9788177819790", 51, categories.get("Self Help"), "https://images.unsplash.com/photo-1506126613408-eca07ce68773?auto=format&fit=crop&w=400&q=80");

            createBook("Daily Habits for Peak Productivity", "Shiv Khera", 
                "'Daily Habits for Peak Productivity' authored by Shiv Khera provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Penguin Random House, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in self help, this publication offers an enriching experience.", 
                664.1, "9788112167619", 123, categories.get("Self Help"), "https://images.unsplash.com/photo-1506126613408-eca07ce68773?auto=format&fit=crop&w=400&q=80");

            createBook("Conquering Anxiety and Stress", "Dr. Alok Sarin", 
                "'Conquering Anxiety and Stress' authored by Dr. Alok Sarin provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Packt Publishing, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in self help, this publication offers an enriching experience.", 
                861.52, "9788188706292", 74, categories.get("Self Help"), "https://images.unsplash.com/photo-1506126613408-eca07ce68773?auto=format&fit=crop&w=400&q=80");

            createBook("The Art of Effective Communication", "Prakhar Gupta", 
                "'The Art of Effective Communication' authored by Prakhar Gupta provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by O'Reilly Media, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in self help, this publication offers an enriching experience.", 
                627.04, "9788193484398", 75, categories.get("Self Help"), "https://images.unsplash.com/photo-1506126613408-eca07ce68773?auto=format&fit=crop&w=400&q=80");

            createBook("Unlocking Unlimited Mind Power", "Eknath Easwaran", 
                "'Unlocking Unlimited Mind Power' authored by Eknath Easwaran provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by O'Reilly Media, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in self help, this publication offers an enriching experience.", 
                453.59, "9788174379184", 78, categories.get("Self Help"), "https://images.unsplash.com/photo-1506126613408-eca07ce68773?auto=format&fit=crop&w=400&q=80");

            createBook("Ancient Civilizations of the Indus Valley", "Upinder Singh", 
                "'Ancient Civilizations of the Indus Valley' authored by Upinder Singh provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Rupa Publications, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in history, this publication offers an enriching experience.", 
                886.21, "9788199920560", 19, categories.get("History"), "https://images.unsplash.com/photo-1461360370896-922624d12aa1?auto=format&fit=crop&w=400&q=80");

            createBook("The Chola Dynasty: Maritime Empires", "K. A. Nilakanta Sastri", 
                "'The Chola Dynasty: Maritime Empires' authored by K. A. Nilakanta Sastri provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Scholastic India, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in history, this publication offers an enriching experience.", 
                421.19, "9788136374371", 11, categories.get("History"), "https://images.unsplash.com/photo-1461360370896-922624d12aa1?auto=format&fit=crop&w=400&q=80");

            createBook("Freedom Struggle of 1857 to 1947", "Bipan Chandra", 
                "'Freedom Struggle of 1857 to 1947' authored by Bipan Chandra provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Bloomsbury Publishing, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in history, this publication offers an enriching experience.", 
                849.91, "9788191020857", 84, categories.get("History"), "https://images.unsplash.com/photo-1461360370896-922624d12aa1?auto=format&fit=crop&w=400&q=80");

            createBook("History of the Mughal Empire", "Jadunath Sarkar", 
                "'History of the Mughal Empire' authored by Jadunath Sarkar provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Jaico Publishing House, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in history, this publication offers an enriching experience.", 
                1116.83, "9788137934054", 15, categories.get("History"), "https://images.unsplash.com/photo-1461360370896-922624d12aa1?auto=format&fit=crop&w=400&q=80");

            createBook("Silk Route and Trade Dynamics", "Sanjeev Sanyal", 
                "'Silk Route and Trade Dynamics' authored by Sanjeev Sanyal provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Scholastic India, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in history, this publication offers an enriching experience.", 
                857.0, "9788134486119", 39, categories.get("History"), "https://images.unsplash.com/photo-1461360370896-922624d12aa1?auto=format&fit=crop&w=400&q=80");

            createBook("Wonders of Quantum Physics", "Dr. Jayant Narlikar", 
                "'Wonders of Quantum Physics' authored by Dr. Jayant Narlikar provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by O'Reilly Media, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in science, this publication offers an enriching experience.", 
                1108.15, "9788167278335", 109, categories.get("Science"), "https://images.unsplash.com/photo-1507668077129-56e32842fceb?auto=format&fit=crop&w=400&q=80");

            createBook("The Biological Blueprint", "Dr. Gagandeep Kang", 
                "'The Biological Blueprint' authored by Dr. Gagandeep Kang provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Rupa Publications, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in science, this publication offers an enriching experience.", 
                903.68, "9788171015614", 39, categories.get("Science"), "https://images.unsplash.com/photo-1507668077129-56e32842fceb?auto=format&fit=crop&w=400&q=80");

            createBook("Space Exploration: ISRO's Journey", "K. Sivan", 
                "'Space Exploration: ISRO's Journey' authored by K. Sivan provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Jaico Publishing House, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in science, this publication offers an enriching experience.", 
                1394.68, "9788182694883", 33, categories.get("Science"), "https://images.unsplash.com/photo-1507668077129-56e32842fceb?auto=format&fit=crop&w=400&q=80");

            createBook("Climate Change and Environmental Futures", "Sunita Narain", 
                "'Climate Change and Environmental Futures' authored by Sunita Narain provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Jaico Publishing House, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in science, this publication offers an enriching experience.", 
                372.17, "9788159227121", 150, categories.get("Science"), "https://images.unsplash.com/photo-1507668077129-56e32842fceb?auto=format&fit=crop&w=400&q=80");

            createBook("Chemistry of Everyday Life", "Dr. C. N. R. Rao", 
                "'Chemistry of Everyday Life' authored by Dr. C. N. R. Rao provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Springer, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in science, this publication offers an enriching experience.", 
                830.73, "9788199226585", 21, categories.get("Science"), "https://images.unsplash.com/photo-1507668077129-56e32842fceb?auto=format&fit=crop&w=400&q=80");

            createBook("Modern Pedagogical Approaches", "Dr. Krishna Kumar", 
                "'Modern Pedagogical Approaches' authored by Dr. Krishna Kumar provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by O'Reilly Media, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in education, this publication offers an enriching experience.", 
                177.6, "9788177859105", 132, categories.get("Education"), "https://images.unsplash.com/photo-1497633762265-9d179a990aa6?auto=format&fit=crop&w=400&q=80");

            createBook("Mastering Quantitative Aptitude", "R. S. Aggarwal", 
                "'Mastering Quantitative Aptitude' authored by R. S. Aggarwal provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Penguin Random House, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in education, this publication offers an enriching experience.", 
                459.84, "9788137269647", 55, categories.get("Education"), "https://images.unsplash.com/photo-1497633762265-9d179a990aa6?auto=format&fit=crop&w=400&q=80");

            createBook("Verbal Reasoning for Competitive Exams", "M. K. Pandey", 
                "'Verbal Reasoning for Competitive Exams' authored by M. K. Pandey provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Scholastic India, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in education, this publication offers an enriching experience.", 
                982.51, "9788198423622", 112, categories.get("Education"), "https://images.unsplash.com/photo-1497633762265-9d179a990aa6?auto=format&fit=crop&w=400&q=80");

            createBook("Educational Psychology for Teachers", "Dr. S. S. Chauhan", 
                "'Educational Psychology for Teachers' authored by Dr. S. S. Chauhan provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Penguin Random House, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in education, this publication offers an enriching experience.", 
                556.21, "9788180567152", 114, categories.get("Education"), "https://images.unsplash.com/photo-1497633762265-9d179a990aa6?auto=format&fit=crop&w=400&q=80");

            createBook("Research Methodology & Data Analysis", "C. R. Kothari", 
                "'Research Methodology & Data Analysis' authored by C. R. Kothari provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Bloomsbury Publishing, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in education, this publication offers an enriching experience.", 
                671.19, "9788187035787", 20, categories.get("Education"), "https://images.unsplash.com/photo-1497633762265-9d179a990aa6?auto=format&fit=crop&w=400&q=80");

            createBook("Grandma's Bag of Stories", "Sudha Murty", 
                "'Grandma's Bag of Stories' authored by Sudha Murty provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Wiley, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in children's books, this publication offers an enriching experience.", 
                590.14, "9788159743541", 71, categories.get("Children's Books"), "https://images.unsplash.com/photo-1512820790803-83ca734da794?auto=format&fit=crop&w=400&q=80");

            createBook("The Magical Adventures of Panchatantra", "Vishnu Sharma", 
                "'The Magical Adventures of Panchatantra' authored by Vishnu Sharma provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Springer, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in children's books, this publication offers an enriching experience.", 
                466.65, "9788127859422", 144, categories.get("Children's Books"), "https://images.unsplash.com/photo-1512820790803-83ca734da794?auto=format&fit=crop&w=400&q=80");

            createBook("Birbal the Wise: Tales of Wit", "Anant Pai", 
                "'Birbal the Wise: Tales of Wit' authored by Anant Pai provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Pearson Education, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in children's books, this publication offers an enriching experience.", 
                1071.55, "9788131359482", 53, categories.get("Children's Books"), "https://images.unsplash.com/photo-1512820790803-83ca734da794?auto=format&fit=crop&w=400&q=80");

            createBook("Adventures of Tenali Raman", "Devdutt Pattanaik", 
                "'Adventures of Tenali Raman' authored by Devdutt Pattanaik provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by McGraw Hill, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in children's books, this publication offers an enriching experience.", 
                911.69, "9788124713128", 55, categories.get("Children's Books"), "https://images.unsplash.com/photo-1512820790803-83ca734da794?auto=format&fit=crop&w=400&q=80");

            createBook("The Little Explorer's Guide to Animals", "Ruskin Bond", 
                "'The Little Explorer's Guide to Animals' authored by Ruskin Bond provides an in-depth and comprehensive coverage tailored for professionals, students, and avid readers alike. Published by Packt Publishing, this book brings together practical real-world insights, clear conceptual explanations, and structured methodology. Readers will discover invaluable knowledge, modern strategies, and actionable advice to master the core topics effectively. Whether you are looking to enhance your understanding or seek a reliable reference guide in children's books, this publication offers an enriching experience.", 
                1181.06, "9788129293759", 80, categories.get("Children's Books"), "https://images.unsplash.com/photo-1512820790803-83ca734da794?auto=format&fit=crop&w=400&q=80");
        }
    }

    private void createBook(String title, String author, String description, Double price, String isbn, Integer stock, Category category, String imageName) {
        Book book = new Book();
        book.setTitle(title);
        book.setAuthor(author);
        book.setDescription(description);
        book.setPrice(price);
        book.setIsbn(isbn);
        book.setStockQuantity(stock);
        book.setCategory(category);
        book.setImageName(imageName);
        bookRepository.save(book);
    }
}
