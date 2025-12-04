package com.example.appbinus.studentattendanceapp.repository;

import static org.junit.jupiter.api.Assertions.*;
import com.example.appbinus.entity.Admin;
import com.example.appbinus.repository.AdminRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class AdminRepositoryTest
{
    @Autowired
    private AdminRepository adminRepository;

    @Test
    void testFindByName_Success()
    {
        Admin admin = new Admin();
        admin.setAdminName("Pandu Wicaksono");
        admin.setAdminEmail("pandu.wicaksono005@binus.ac.id");
        admin.setAdminPassword("pandu123");
        adminRepository.save(admin);

        List<Admin> admins = adminRepository.findAllByAdminName("Pandu Wicaksono");
        assertEquals("Pandu Wicaksono", admins.getFirst().getAdminName());
    }

    @Test
    void testFindByName_Incomplete()
    {
        Admin admin = new Admin();
        admin.setAdminName("Pandu Wicaksono");
        admin.setAdminEmail("pandu.wicaksono005@binus.ac.id");
        admin.setAdminPassword("pandu123");
        adminRepository.save(admin);

        List<Admin> admins = adminRepository.findAllByAdminName("Pandu");
        assertEquals(0, admins.size());
    }

    @Test
    void testFindByNameLikeIgnoreCase_Complete()
    {
        Admin admin = new Admin();
        admin.setAdminName("Pandu Wicaksono");
        admin.setAdminEmail("pandu.wicaksono005@binus.ac.id");
        admin.setAdminPassword("pandu123");
        adminRepository.save(admin);

        List<Admin> admins = adminRepository.findAllByAdminNameLikeIgnoreCase("P%");
        assertEquals(1, admins.size());
    }
}
