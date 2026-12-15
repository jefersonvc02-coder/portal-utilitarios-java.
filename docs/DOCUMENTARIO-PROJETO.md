# Documentário do Projeto — Portal Utilitário

## 1. Contexto
Projeto em equipe (Java + Spring Boot + HTML/CSS/JS) com 4 utilitários: IMC, Calculadora, Temperatura e Signos. A atividade pedia a construção da parte de acesso (login/cadastro) e integração com o portal.

## 2. Problema
- O portal tinha os utilitários, mas faltava uma entrada de acesso (login/cadastro) com identidade visual do projeto.
- Era preciso integrar sem quebrar o que o grupo já tinha feito.
- Havia rotinas em estágios diferentes (IMC/Calculadora já com backend; Temperatura/Signos ainda pendentes).

## 3. Objetivo
Entregar um fluxo completo e funcional:
criar conta → entrar → boas-vindas → usar o portal (utilitários) → gerenciar a própria conta (CRUD).

## 4. Solução
- Criar tela de **login/cadastro/recuperação** com interface própria (Portal Utilitário).
- Implementar backend de autenticação em Java (Spring) com armazenamento em memória.
- Criar tela de **boas-vindas** apresentando os 4 utilitários antes de entrar.
- Conectar o portal às APIs Java já existentes (IMC e Calculadora).
- Deixar Temperatura e Signos preparados para responder quando o backend for integrado.
- Adicionar **Minha Conta (CRUD)** para consultar, atualizar e excluir.

## 5. Decisões
- **Sem banco de dados:** usar memória (`ConcurrentHashMap`) para simplificar e focar na lógica.
- **E-mail fixo `@portal.com`:** mesmo padrão do login/cadastro, também na atualização.
- **Front + Back conectados:** login/cadastro/CRUD chamam API Java (`/api/auth/...`).
- **Não mexer na lógica das rotinas do grupo:** apenas integrar a interface às APIs existentes.
- **UI consistente:** mesmo tema/identidade no login e no portal (claro/escuro).

## 6. Trajetória (passo a passo)
1. Estudo do código do colega (estrutura Spring Boot: controller/service/dto).
2. Criação da interface de login/cadastro.
3. Implementação do AuthService/AuthController (cadastro, login, recuperação).
4. Criação da tela de boas-vindas e do portal com os 4 utilitários.
5. Integração do front com as APIs de IMC e Calculadora.
6. Ajustes de UX (textos, tema, ícones, validações, máscara de telefone).
7. Implementação do CRUD “Minha Conta” (consultar/atualizar/excluir).
8. Inclusão de dados do IMC e do Signo na consulta da conta.
9. Testes manuais/automáticos do fluxo completo.
10. Publicação no GitHub.

## 7. Os 4 utilitários (estado)
- **IMC:** integrado (backend + front) — calcula e mostra resultado.
- **Calculadora:** integrada (backend + front) — calcula e mostra resultado.
- **Temperatura:** front pronto; backend pendente de integração do grupo.
- **Signos:** front pronto; backend pendente de integração do grupo.

## 8. CRUD (Minha Conta)
- **Criar:** cadastro.
- **Consultar:** busca conta por e-mail (mostra e-mail, telefone, IMC e signo).
- **Atualizar:** altera e-mail e/ou senha e/ou telefone (com senha atual).
- **Excluir:** remove conta (com confirmação).

## 9. Resultado
Portal com acesso funcional, interface integrada e lógica de CRUD aplicada. O projeto ficou pronto para apresentação e para o grupo concluir Temperatura/Signos no backend.

## 10. Limitações
- Dados em memória (reiniciar o servidor apaga contas).
- Temperatura e Signos dependem da implementação do backend pelo grupo.
- Sem autenticação por sessão/token (projeto didático).
