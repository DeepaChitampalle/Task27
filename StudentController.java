package com.example.springday11.controller;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/students")
public class StudentController {
        private static final Logger logger =
                LoggerFactory.getLogger(StudentController.class);

        @GetMapping("/{id}")
        public String getStudent(@PathVariable int id) {

            logger.info("Received request to fetch student with id: {}", id);

            if (id <= 0) {
                logger.warn("Invalid student id: {}", id);
                return "Invalid Student ID";
            }

            logger.debug("Student id validation passed");
            return "Student with ID " + id;
        }

        
}






