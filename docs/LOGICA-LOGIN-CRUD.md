# Documentação da lógica — Login, Cadastro, Interface e CRUD

## O que foi implementado
- Tela de **login** e **cadastro** (front-end) com e-mail `@portal.com` fixo.
- **Recuperação de senha** (confirmar e-mail e salvar nova senha).
- Tela de **boas-vindas** antes de entrar no portal.
- **Interface do portal** no mesmo estilo (tema claro/escuro).
- Área **Minha Conta** com CRUD (consultar, atualizar, excluir).

## Lógica do cadastro
1. Usuário informa e-mail (nome), telefone e senha.
2. O front normaliza o e-mail para `nome@portal.com`.
3. O back valida:
   - e-mail válido e com domínio `@portal.com`;
   - telefone com DDD (10 ou 11 dígitos);
   - senha preenchida e confirmação igual (até 12 caracteres).
4. Se já existe conta com o e-mail, retorna erro.
5. Se estiver ok, salva o usuário em memória (`ConcurrentHashMap`).

## Lógica do login
1. Usuário informa e-mail e senha.
2. O back normaliza o e-mail e busca o usuário em memória.
3. Se não existir, retorna “conta não encontrada”.
4. Se a senha não confere, retorna “e-mail ou senha incorretos”.
5. Se estiver ok, retorna sucesso e o front vai para a tela de boas-vindas.

## Lógica de recuperação de senha
1. Usuário informa o e-mail.
2. Back confirma se o e-mail existe.
3. Usuário informa a nova senha e confirmação.
4. Back valida a senha e atualiza em memória.

## Lógica do CRUD (Minha Conta)
- **Criar:** cadastro.
- **Consultar:** busca a conta pelo e-mail e mostra e-mail, telefone, IMC (peso/altura/resultado) e signo (data/resultado).
- **Atualizar:** exige senha atual; permite alterar e-mail e/ou senha e/ou telefone.
- **Excluir:** exige senha atual e remove a conta da memória.

## Observações
- Dados ficam **em memória** (sem banco): ao reiniciar o servidor, zera.
- O front chama a API Java (`/api/auth/...`).
- O IMC/Signo consultado na conta é salvo quando o usuário calcula/consulta no portal.
