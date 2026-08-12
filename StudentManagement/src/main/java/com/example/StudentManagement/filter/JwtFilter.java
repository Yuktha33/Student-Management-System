package com.example.StudentManagement.filter;

import com.example.StudentManagement.Repository.StudentRepo;
import com.example.StudentManagement.model.StudentModel;
import com.example.StudentManagement.model.UserPrincipal;
import com.example.StudentManagement.service.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
@Component
public class JwtFilter extends OncePerRequestFilter {
    @Autowired
    StudentRepo studentRepo;
    @Autowired
    JwtService jwtService;
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String header=request.getHeader("Authorization");
        String username=null;
        String token=null;
        if(header!=null && header.startsWith("Bearer ")){
            token=header.substring(7);
            username=jwtService.getUserName(token);
        }
        if(username!=null && SecurityContextHolder.getContext().getAuthentication()==null){
            StudentModel studentModel=studentRepo.findByName(username);
            UserPrincipal userPrincipal=new UserPrincipal(studentModel);
            if(jwtService.validateToken(token,userPrincipal)){
                UsernamePasswordAuthenticationToken authenticationToken=new UsernamePasswordAuthenticationToken(userPrincipal,null,userPrincipal.getAuthorities());
                SecurityContextHolder.getContext().setAuthentication(authenticationToken);
            }
        }
        filterChain.doFilter(request,response);

    }

}
