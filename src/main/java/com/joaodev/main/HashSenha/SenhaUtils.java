package com.joaodev.main.HashSenha;

import org.mindrot.jbcrypt.BCrypt;

public class SenhaUtils {

    // gera o hash da senha
    public static String hash(String senha) {
        return BCrypt.hashpw(senha, BCrypt.gensalt(12));
    }

    // valida senha digitada com hash salvo
    public static boolean verificar(String senhaDigitada, String hashSalvo) {
        return BCrypt.checkpw(senhaDigitada, hashSalvo);
    }
}
