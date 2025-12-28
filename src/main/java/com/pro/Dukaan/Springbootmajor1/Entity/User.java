package com.pro.Dukaan.Springbootmajor1.Entity;


import com.pro.Dukaan.Springbootmajor1.Extra.Provider;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Builder
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class User implements UserDetails {

    @Id
    private String id;
    private String name;
    @Column(unique = true)
    private String email;
    private String password;
    private String gender;
    private String image;
    @OneToMany(mappedBy = "user", cascade = CascadeType.REMOVE)
    private List<Order> orderList = new ArrayList<>();
    @ManyToMany(fetch =  FetchType.EAGER,cascade =  CascadeType.ALL)
    private List<Role> roleList = new ArrayList<>();
    private Provider provider;


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        Set<GrantedAuthority> set = roleList.stream().map(role -> new SimpleGrantedAuthority(role.getRole())).collect(Collectors.toSet());
        return set;
    }

    @Override
    public String getUsername() {
        return name;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
