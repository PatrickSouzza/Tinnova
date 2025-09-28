# Tinnova Teste 

## 📋 Pré-requisitos

- [Docker](https://www.docker.com/get-started) (versão 20.10+)
- [Docker Compose](https://docs.docker.com/compose/install/) (versão 2.0+)
- Git


## Como Executar

### 1. Clone e prepare o projeto
```bash
git clone

cd .\Tinnova-main\tinnovaTeste\
```

### Subir todos os serviços em background
```bash
docker-compose up -d
```

Aguarde alguns minutos para inicialização completa, em caso de iniciar o frontend e não conter registros aguarde e atualize a pagina.



### 2. Acesse a aplicação

## Frontend (Aplicação): http://localhost:4200

A aplicação roda um arquivo .sql para não deixar o banco vazio e todos veiculos lá cadastrados são do mês passado ao moento iniciado, portanto se tentar usar o veiculos cadastrados da ultima semana ele não retornará nenhum registro, foi deixado assim para facilitar a vizualização de novos registros.

* <b>Como Criar um novo registro: </b>
    <p>Ao final da pagina existe um campo que será usado para Cadastrar e atualizar registros.

* <b>Como atualizar um registro: </b>
    <p>Na tabela de Veiculos Clique em editar e depois vá para o campo de edição.

* <b>Como utilizar o patch: </b> 
    <p>Para o patch foi utilizado o botão de marcar como disponivel/vendido

