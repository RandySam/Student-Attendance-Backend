package com.example.appbinus.studentattendanceapp.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class AttendanceRepositoryTest
{
    @Autowired
    AttendanceRepositoryTest attendanceRepository;

    @Test
    void testFilterAttendance__Incomplete()
    {
        
    }
}
