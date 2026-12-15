package br.edu.senac.portalutilitarios.service.auth;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;

@Service
public class AuthService {

    public static class Usuario {
        public final String email;
        public String telefone;
        public String senha;
        public String ultimoImc = "";
        public String imcPeso = "";
        public String imcAltura = "";
        public String ultimoSigno = "";
        public String signoNascimento = "";
        public Usuario(String email, String telefone, String senha) {
            this.email = email;
            this.telefone = telefone;
            this.senha = senha;
        }
    }

    private final Map<String, Usuario> usuarios = new ConcurrentHashMap<>();

    public synchronized String cadastrar(String email, String telefone, String senha, String senha2) {
        String e = normalizarEmail(email);
        String t = normalizarTelefone(telefone);
        if (e.isEmpty() || !e.endsWith("@portal.com") || e.indexOf('@') <= 0) return "Informe um e-mail válido (@portal.com).";
        if (t.length() < 10 || t.length() > 11) return "Informe um telefone com DDD (10 ou 11 números).";
        String err = validarSenha(senha, senha2);
        if (err != null) return err;
        if (usuarios.containsKey(e)) return "Este e-mail já tem conta. Faça login.";
        usuarios.put(e, new Usuario(e, t, senha));
        return null;
    }

    public static class LoginResultado {
        public final Usuario usuario;
        public final String erro;
        public LoginResultado(Usuario u, String e) { this.usuario = u; this.erro = e; }
    }

    public synchronized LoginResultado loginDetalhado(String email, String senha) {
        String e = normalizarEmail(email);
        if (e.isEmpty() || !e.endsWith("@portal.com")) return new LoginResultado(null, "Informe seu e-mail.");
        if (senha == null || senha.isEmpty()) return new LoginResultado(null, "Informe sua senha.");
        Usuario u = usuarios.get(e);
        if (u == null) return new LoginResultado(null, "Este e-mail ainda não tem conta. Crie sua conta para continuar.");
        if (!u.senha.equals(senha)) return new LoginResultado(null, "E-mail ou senha incorretos. Confira seus dados.");
        return new LoginResultado(u, null);
    }

    public synchronized String confirmarRecuperacao(String email) {
        String e = normalizarEmail(email);
        if (e.isEmpty() || !e.endsWith("@portal.com")) return "Informe seu e-mail cadastrado.";
        if (!usuarios.containsKey(e)) return "E-mail não encontrado. Confira ou crie uma conta.";
        return null;
    }

    public synchronized String salvarNovaSenha(String email, String senha, String senha2) {
        String e = normalizarEmail(email);
        if (!usuarios.containsKey(e)) return "E-mail não encontrado. Volte e confirme seu e-mail.";
        String err = validarSenha(senha, senha2);
        if (err != null) return err;
        usuarios.get(e).senha = senha;
        return null;
    }

    public synchronized LoginResultado consultarConta(String email, String senha) {
        return loginDetalhado(email, senha);
    }

    public synchronized Usuario buscarConta(String email) {
        String e = normalizarEmail(email);
        if (e.isEmpty() || !e.endsWith("@portal.com")) return null;
        return usuarios.get(e);
    }

    public synchronized String atualizarConta(String email, String senhaAtual, String novoEmail, String novoTelefone, String novaSenha, String novaSenha2) {
        LoginResultado r = loginDetalhado(email, senhaAtual);
        if (r.erro != null) return "Senha atual incorreta ou conta não encontrada.";
        Usuario u = r.usuario;
        boolean mudou = false;
        String emailAtual = normalizarEmail(email);
        String novoEmailNorm = (novoEmail == null || novoEmail.trim().isEmpty()) ? "" : normalizarEmail(novoEmail);

        if (!novoEmailNorm.isEmpty() && !novoEmailNorm.equals(emailAtual)) {
            if (!novoEmailNorm.endsWith("@portal.com") || novoEmailNorm.indexOf('@') <= 0) return "Informe um novo e-mail válido (@portal.com).";
            if (usuarios.containsKey(novoEmailNorm)) return "Esse novo e-mail já está em uso.";
            usuarios.remove(emailAtual);
            Usuario novo = new Usuario(novoEmailNorm, u.telefone, u.senha);
            usuarios.put(novoEmailNorm, novo);
            u = novo;
            emailAtual = novoEmailNorm;
            mudou = true;
        }
        if (novoTelefone != null && !novoTelefone.trim().isEmpty()) {
            String t = normalizarTelefone(novoTelefone);
            if (t.length() < 10 || t.length() > 11) return "Informe um telefone com DDD (10 ou 11 números).";
            u.telefone = t;
            mudou = true;
        }
        if (novaSenha != null && !novaSenha.isEmpty()) {
            String err = validarSenha(novaSenha, novaSenha2);
            if (err != null) return err;
            u.senha = novaSenha;
            mudou = true;
        }
        if (!mudou) return "Nada para atualizar. Preencha novo e-mail, novo telefone ou nova senha.";
        return null;
    }

    public synchronized String excluirConta(String email, String senha) {
        LoginResultado r = loginDetalhado(email, senha);
        if (r.erro != null) return "Senha incorreta ou conta não encontrada.";
        usuarios.remove(normalizarEmail(email));
        return null;
    }

    public static String normalizarEmail(String email) {
        if (email == null) return "";
        String e = email.trim().toLowerCase();
        if (e.isEmpty()) return "";
        if (!e.contains("@")) e = e + "@portal.com";
        return e;
    }

    public static String normalizarTelefone(String tel) {
        if (tel == null) return "";
        return tel.replaceAll("\\D", "");
    }

    public static String validarSenha(String senha, String senha2) {
        if (senha == null || senha.isEmpty()) return "Informe a senha.";
        if (senha.length() < 1) return "Informe a senha.";
        if (senha.length() > 12) return "A senha deve ter no máximo 12 caracteres.";
        if (senha2 == null || !senha.equals(senha2)) return "As senhas não conferem.";
        return null;
    }


    public synchronized void salvarImc(String email, String valor, String detalhe, String peso, String altura) {
        Usuario u = usuarios.get(normalizarEmail(email));
        if (u == null) return;
        String v = valor == null ? "" : valor.trim();
        String d = detalhe == null ? "" : detalhe.trim();
        u.ultimoImc = (v + (d.isEmpty() ? "" : " (" + d + ")")).trim();
        u.imcPeso = peso == null ? "" : peso.trim();
        u.imcAltura = altura == null ? "" : altura.trim();
    }

    public synchronized void salvarSigno(String email, String valor, String nascimento) {
        Usuario u = usuarios.get(normalizarEmail(email));
        if (u == null) return;
        u.ultimoSigno = valor == null ? "" : valor.trim();
        u.signoNascimento = nascimento == null ? "" : nascimento.trim();
    }
    public static String mascaraTelefone(String t) {
        String d = normalizarTelefone(t);
        if (d.length() == 11) return "(" + d.substring(0,2) + ") " + d.substring(2,7) + "-" + d.substring(7);
        if (d.length() == 10) return "(" + d.substring(0,2) + ") " + d.substring(2,6) + "-" + d.substring(6);
        return d;
    }
}
