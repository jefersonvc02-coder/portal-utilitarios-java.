package br.edu.senac.portalutilitarios.controller.auth;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.edu.senac.portalutilitarios.service.auth.AuthService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/cadastro")
    public ResponseEntity<?> cadastro(@RequestBody Map<String, String> body) {
        String erro = authService.cadastrar(
                body.getOrDefault("email", ""),
                body.getOrDefault("telefone", ""),
                body.getOrDefault("senha", ""),
                body.getOrDefault("senha2", ""));
        if (erro != null) return ResponseEntity.badRequest().body(Map.of("ok", false, "erro", erro));
        String email = AuthService.normalizarEmail(body.get("email"));
        return ResponseEntity.status(201).body(Map.of("ok", true, "mensagem", "Conta criada com sucesso.", "email", email));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        AuthService.LoginResultado r = authService.loginDetalhado(body.getOrDefault("email", ""), body.getOrDefault("senha", ""));
        if (r.erro != null) {
            return ResponseEntity.status(401).body(Map.of("ok", false, "erro", r.erro));
        }
        AuthService.Usuario u = r.usuario;
        return ResponseEntity.ok(Map.of("ok", true, "mensagem", "Bem-vindo!", "dados", Map.of("email", u.email, "telefone", AuthService.mascaraTelefone(u.telefone))));
    }

    @PostMapping("/recuperar/confirmar")
    public ResponseEntity<?> recuperarConfirmar(@RequestBody Map<String, String> body) {
        String erro = authService.confirmarRecuperacao(body.getOrDefault("email", ""));
        if (erro != null) return ResponseEntity.badRequest().body(Map.of("ok", false, "erro", erro));
        return ResponseEntity.ok(Map.of("ok", true, "mensagem", "E-mail confirmado. Defina sua nova senha."));
    }

    @PostMapping("/recuperar/salvar")
    public ResponseEntity<?> recuperarSalvar(@RequestBody Map<String, String> body) {
        String erro = authService.salvarNovaSenha(body.getOrDefault("email", ""), body.getOrDefault("senha", ""), body.getOrDefault("senha2", ""));
        if (erro != null) return ResponseEntity.badRequest().body(Map.of("ok", false, "erro", erro));
        return ResponseEntity.ok(Map.of("ok", true, "mensagem", "Senha alterada com sucesso."));
    }

    @PostMapping("/conta/consultar")
    public ResponseEntity<?> consultarConta(@RequestBody Map<String, String> body) {
        AuthService.Usuario u = authService.buscarConta(body.getOrDefault("email", ""));
        if (u == null) return ResponseEntity.status(404).body(Map.of("ok", false, "erro", "Conta não encontrada."));
        return ResponseEntity.ok(Map.of("ok", true, "dados", Map.of(
                "email", u.email,
                "telefone", AuthService.mascaraTelefone(u.telefone),
                "imc", u.ultimoImc == null ? "" : u.ultimoImc,
                "imcPeso", u.imcPeso == null ? "" : u.imcPeso,
                "imcAltura", u.imcAltura == null ? "" : u.imcAltura,
                "signo", u.ultimoSigno == null ? "" : u.ultimoSigno,
                "signoNascimento", u.signoNascimento == null ? "" : u.signoNascimento
        )));
    }

    @PostMapping("/conta/salvar-imc")
    public ResponseEntity<?> salvarImc(@RequestBody Map<String, String> body) {
        authService.salvarImc(body.getOrDefault("email", ""), body.getOrDefault("valor", ""), body.getOrDefault("detalhe", ""), body.getOrDefault("peso", ""), body.getOrDefault("altura", ""));
        return ResponseEntity.ok(Map.of("ok", true));
    }

    @PostMapping("/conta/salvar-signo")
    public ResponseEntity<?> salvarSigno(@RequestBody Map<String, String> body) {
        authService.salvarSigno(body.getOrDefault("email", ""), body.getOrDefault("valor", ""), body.getOrDefault("nascimento", ""));
        return ResponseEntity.ok(Map.of("ok", true));
    }

    @PostMapping("/conta/atualizar")
    public ResponseEntity<?> atualizarConta(@RequestBody Map<String, String> body) {
        String erro = authService.atualizarConta(
                body.getOrDefault("email", ""),
                body.getOrDefault("senhaAtual", ""),
                body.getOrDefault("novoEmail", ""),
                body.getOrDefault("novoTelefone", ""),
                body.getOrDefault("novaSenha", ""),
                body.getOrDefault("novaSenha2", ""));
        if (erro != null) return ResponseEntity.badRequest().body(Map.of("ok", false, "erro", erro));
        return ResponseEntity.ok(Map.of("ok", true, "mensagem", "Conta atualizada com sucesso."));
    }

    @PostMapping("/conta/excluir")
    public ResponseEntity<?> excluirConta(@RequestBody Map<String, String> body) {
        String erro = authService.excluirConta(body.getOrDefault("email", ""), body.getOrDefault("senha", ""));
        if (erro != null) return ResponseEntity.badRequest().body(Map.of("ok", false, "erro", erro));
        return ResponseEntity.ok(Map.of("ok", true, "mensagem", "Conta excluída com sucesso."));
    }
}
