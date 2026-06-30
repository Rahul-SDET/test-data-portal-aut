package com.rahul.sdet.aut.config;

import com.rahul.sdet.aut.domain.AppUser;
import com.rahul.sdet.aut.domain.TestRecord;
import com.rahul.sdet.aut.repository.AppUserRepository;
import com.rahul.sdet.aut.repository.TestRecordRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * Seeds a deterministic baseline so automation suites have predictable fixtures
 * on a fresh environment (local dev, CI container, etc). Idempotent: only seeds
 * when the tables are empty, so re-runs against a persistent MySQL don't duplicate data.
 */
@Component
public class DataSeeder implements CommandLineRunner {

    private final AppUserRepository userRepository;
    private final TestRecordRepository recordRepository;
    private final PasswordEncoder passwordEncoder;

    public DataSeeder(AppUserRepository userRepository, TestRecordRepository recordRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.recordRepository = recordRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (userRepository.count() == 0) {
            userRepository.save(new AppUser("admin", passwordEncoder.encode("Admin@123"), "ADMIN"));
            userRepository.save(new AppUser("tester", passwordEncoder.encode("Tester@123"), "TESTER"));
        }

        if (recordRepository.count() == 0) {
            recordRepository.save(new TestRecord("Patient Demographics Migration", "VALIDATED",
                    "Validates demographic fields post Oracle-to-PostgreSQL migration", "rahul"));
            recordRepository.save(new TestRecord("Lab Results Batch 12", "PENDING",
                    "Pending QA sign-off on lab result mapping", "rahul"));
            recordRepository.save(new TestRecord("Adverse Event Log Sync", "REJECTED",
                    "Rejected due to mismatched event codes", "qa-team"));
        }
    }
}
