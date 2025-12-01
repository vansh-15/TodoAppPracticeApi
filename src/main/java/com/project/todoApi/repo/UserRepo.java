package com.project.todoApi.repo;

import com.project.todoApi.model.UserModel;
import jakarta.persistence.Table;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<UserModel,Integer> {

    UserModel findByUsername(String username);

}
