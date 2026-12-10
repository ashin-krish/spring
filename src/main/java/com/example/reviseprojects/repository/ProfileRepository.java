package com.example.reviseprojects.repository;

import com.example.reviseprojects.entity.Profile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfileRepository extends JpaRepository<Profile,Long> {
}
