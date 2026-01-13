package com.backend.wacdo.service;

import com.backend.wacdo.dto.LoginRequest;
import com.backend.wacdo.dto.LoginResponse;
import com.backend.wacdo.model.Collaborateur;
import com.backend.wacdo.repository.CollaborateurRepository;
import com.backend.wacdo.security.SecParams;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class AuthService {

    @Autowired
    private CollaborateurRepository collaborateurRepository;

    public LoginResponse authenticate(LoginRequest loginRequest) throws Exception {
        Collaborateur collaborateur = collaborateurRepository
                .findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new Exception("Utilisateur non trouvé"));

        if (!collaborateur.getMotDePasse().equals(loginRequest.getMotDePasse())) {
            throw new Exception("Mot de passe incorrect");
        }

        List<String> roles = new ArrayList<>();
        if (collaborateur.getAdministrateur()) {
            roles.add("ADMIN");
        } else {
            roles.add("USER");
        }

        String token = JWT.create()
                .withSubject(collaborateur.getEmail())
                .withClaim("roles", roles)
                .sign(Algorithm.HMAC256(SecParams.SECRET));

        return new LoginResponse(token, collaborateur.getEmail(),
                collaborateur.getNom(), collaborateur.getPrenom());
    }
}
