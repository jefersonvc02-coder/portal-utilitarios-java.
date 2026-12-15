# Documentário do Projeto — Portal Utilitário (o que eu fiz)

## 1. Contexto
Projeto em equipe (Java + Spring Boot + HTML/CSS/JS). Minha parte foi criar e integrar a entrada do sistema (login/cadastro) e a interface do portal, conectando com o que o grupo já tinha.

## 2. Problema
- Faltava uma entrada de acesso (login/cadastro) com identidade visual do projeto.
- Era preciso integrar sem quebrar o que o grupo já tinha feito.
- O fluxo precisava ficar simples e claro para o usuário.

## 3. Objetivo
Entregar um fluxo completo:
criar conta → entrar → boas-vindas → entrar no portal → gerenciar a própria conta (CRUD).

## 4. Solução
- Criar tela de **login/cadastro/recuperação** com interface própria (Portal Utilitário).
- Implementar backend de autenticação em Java (Spring) com armazenamento em memória.
- Criar tela de **boas-vindas** antes de entrar no portal.
- Integrar a interface do portal ao projeto do grupo.
- Adicionar **Minha Conta (CRUD)** para consultar, atualizar e excluir.

## 5. Decisões
- **Sem banco de dados:** usar memória (`ConcurrentHashMap`) para simplificar e focar na lógica.
- **E-mail fixo `@portal.com`:** mesmo padrão do login/cadastro, também na atualização.
- **Front + Back conectados:** login/cadastro/CRUD chamam API Java (`/api/auth/...`).
- **Não mexer na lógica das rotinas do grupo:** só integrar a interface.
- **UI consistente:** mesmo tema/identidade no login e no portal (claro/escuro).

## 6. Trajetória (passo a passo)
1. Estudo do código do projeto do grupo.
2. Criação da interface de login/cadastro.
3. Implementação do AuthService/AuthController (cadastro, login, recuperação).
4. Criação da tela de boas-vindas e da interface do portal.
5. Integração do front com o backend de autenticação.
6. Ajustes de UX (textos, tema, ícones, validações, máscara de telefone).
7. Implementação do CRUD “Minha Conta” (consultar/atualizar/excluir).
8. Testes do fluxo completo.
9. Publicação no GitHub.

## 7. CRUD (Minha Conta)
- **Criar:** cadastro.
- **Consultar:** busca conta por e-mail (mostra e-mail, telefone, IMC e signo salvos na conta).
- **Atualizar:** altera e-mail e/ou senha e/ou telefone (com senha atual).
- **Excluir:** remove conta (com confirmação).

## 8. Resultado
Acesso funcional com interface integrada e lógica de CRUD aplicada, pronto para apresentação e para o grupo seguir integrando o restante.

## 9. Limitações
- Dados em memória (reiniciar o servidor apaga contas).
- Sem autenticação por sessão/token (projeto didático).
