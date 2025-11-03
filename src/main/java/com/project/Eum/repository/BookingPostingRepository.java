package com.project.Eum.repository;

import com.project.Eum.domain.Posting;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingPostingRepository extends JpaRepository<Posting, Long> {

}
