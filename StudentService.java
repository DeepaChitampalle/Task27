package com.example.springday11.service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
@Service
public class StudentService {
        private static final Logger logger =
                LoggerFactory.getLogger(StudentService.class);

        public void processStudent(int id) {

            logger.info("Processing student with id: {}", id);

            try {
                logger.debug("Student processing logic executed successfully");
            } catch (Exception e) {
                logger.error("Error while processing student", e);
            }
        }
}



