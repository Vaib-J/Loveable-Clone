package com.vaib_j.projects.lovable_clone.entity;


import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;


@FieldDefaults(level = AccessLevel.PRIVATE)
@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "users")
public class User {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   Long id;

   @Column(nullable = false)
   String name;
   @Column(unique = true)
   String email;

   String passwordHash;

   String avatarUrl;

   @CreationTimestamp
   Instant createdAt;
   @UpdateTimestamp
   Instant updatedAt;

   Instant deletedAt; //soft delete
}
