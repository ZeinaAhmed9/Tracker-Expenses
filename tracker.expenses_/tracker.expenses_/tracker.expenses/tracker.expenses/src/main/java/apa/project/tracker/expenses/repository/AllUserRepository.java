package apa.project.tracker.expenses.repository;

import apa.project.tracker.expenses.model.Admin;
import apa.project.tracker.expenses.model.GeneralUser;
import apa.project.tracker.expenses.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AllUserRepository extends JpaRepository<GeneralUser,Long> {
    Optional<GeneralUser> findByEmail (String email);//both admin and user
    Optional<GeneralUser> findByUsername(String username);

    Optional<User> findUserByEmail(String email);
    Optional<User> findUserById(Long id);
    Optional<Admin> findAdminById(Long id);
    Optional<Admin> findAdminByEmail(String email);
}
