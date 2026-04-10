package dao;

import dto.teladto;

public class teladao{
    public String verificarsituacao(teladto usuario){
    String nome = "admin";
    String senha = "1234";
        if(usuario.getusuario().equals(nome) && usuario.getsenha().equals(senha)){
            return "Login realizado com sucesso!";
        }else{
            return "Usuário ou senha incorretos!";
        }       
    }
}
