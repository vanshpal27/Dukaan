package com.pro.Dukaan.Springbootmajor1.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Role {

    @Id
    String id;
    String role;
    @ManyToMany(mappedBy = "roleList",fetch = FetchType.LAZY)
    List<User> userList = new ArrayList();
}
