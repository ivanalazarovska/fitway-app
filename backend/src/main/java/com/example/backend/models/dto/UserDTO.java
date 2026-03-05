package com.example.backend.models.dto;

import com.example.backend.models.enumerations.Role;
import com.example.backend.models.enumerations.UserStatus;
import lombok.Data;

import java.time.LocalDate;

public class UserDTO {

        private Long id;
        private String username;
        private String name;
        private String surname;
        private String email;
        private Role role;
        private UserStatus status;
        private String profileImage; // URL или име на слика
        private int totalPoints;

        private String goal;

        private Integer goalPoints;




        public Integer getGoalPoints() { return goalPoints; }

        public void setGoalPoints(Integer goalPoints) { this.goalPoints = goalPoints; }

        public int getTotalPoints() {
                return totalPoints;
        }

        public void setTotalPoints(int totalPoints) {
                this.totalPoints = totalPoints;
        }
        public String getGoal(){ return goal; }

        public void setGoal(String goal){this.goal=goal; }


        public String getProfileImage() { return profileImage; }

        public void setProfileImage(String profileImage) { this.profileImage = profileImage; }

        public Long getId() {
                return id;
        }

        public void setId(Long id) {
                this.id = id;
        }

        public String getUsername() {
                return username;
        }

        public void setUsername(String username) {
                this.username = username;
        }

        public String getName() {
                return name;
        }

        public void setName(String name) {
                this.name = name;
        }

        public String getSurname() {
                return surname;
        }

        public void setSurname(String surname) {
                this.surname = surname;
        }

        public String getEmail() {
                return email;
        }

        public void setEmail(String email) {
                this.email = email;
        }

        public Role getRole() {
                return role;
        }

        public void setRole(Role role) {
                this.role = role;
        }

        public UserStatus getStatus() {
                return status;
        }

        public void setStatus(UserStatus status) {
                this.status = status;
        }


}
