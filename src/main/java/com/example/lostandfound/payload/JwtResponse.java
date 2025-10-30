package com.example.lostandfound.payload;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class JwtResponse { private String token; private String email; private String name; }
