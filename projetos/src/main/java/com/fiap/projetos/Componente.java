package com.fiap.projetos;
import java.time.Instant;

import org.springframework.stereotype.Component;

@Component
public class Componente {

    public Instant agora(){
        return Instant.now();
    }
    
}
