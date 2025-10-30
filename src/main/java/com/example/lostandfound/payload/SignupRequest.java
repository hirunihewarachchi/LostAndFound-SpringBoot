package com.example.lostandfound.payload;

import lombok.Data;
import com.example.lostandfound.model.Role;

@Data
public class SignupRequest { private String name; private String email; private String password; private Role role; }
