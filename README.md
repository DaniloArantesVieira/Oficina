# Oficina mecanica - Spring Boot com dois microservicos

Projeto pratico de Sistemas Distribuidos com dois microservicos Spring Boot independentes:

- `microservico-clientes`: cadastro de clientes, porta `8081`.
- `microservico-agendamentos`: cadastro de servicos/agendamentos, porta `8082`.

O microservico de agendamentos consulta `GET http://localhost:8081/clientes/{clienteId}` antes de criar ou atualizar um agendamento.

## Requisitos

- JDK instalado, nao apenas JRE.
- O projeto inclui Maven Wrapper (`mvnw.cmd`), entao nao precisa instalar Maven globalmente.

Nesta maquina existe um JDK em:

```powershell
C:\Users\Danilo Arantes\AppData\Local\Programs\Eclipse Adoptium\jdk-25.0.2.10-hotspot
```

Antes de rodar comandos no PowerShell:

```powershell
$env:JAVA_HOME='C:\Users\Danilo Arantes\AppData\Local\Programs\Eclipse Adoptium\jdk-25.0.2.10-hotspot'
$env:Path="$env:JAVA_HOME\bin;$env:Path"
```

## Como testar

Em um terminal:

```powershell
cd microservico-clientes
.\mvnw.cmd test
```

Em outro terminal:

```powershell
cd microservico-agendamentos
.\mvnw.cmd test
```

## Como executar

Terminal 1:

```powershell
$env:JAVA_HOME='C:\Users\Danilo Arantes\AppData\Local\Programs\Eclipse Adoptium\jdk-25.0.2.10-hotspot'
$env:Path="$env:JAVA_HOME\bin;$env:Path"
cd microservico-clientes
.\mvnw.cmd spring-boot:run
```

Terminal 2:

```powershell
$env:JAVA_HOME='C:\Users\Danilo Arantes\AppData\Local\Programs\Eclipse Adoptium\jdk-25.0.2.10-hotspot'
$env:Path="$env:JAVA_HOME\bin;$env:Path"
cd microservico-agendamentos
.\mvnw.cmd spring-boot:run
```

## URLs

Clientes:

- API: `http://localhost:8081/clientes`
- Swagger: `http://localhost:8081/swagger-ui.html`
- H2 Console: `http://localhost:8081/h2-console`
- JDBC URL H2: `jdbc:h2:mem:clientesdb`

Agendamentos:

- API: `http://localhost:8082/agendamentos`
- Swagger: `http://localhost:8082/swagger-ui.html`
- H2 Console: `http://localhost:8082/h2-console`
- JDBC URL H2: `jdbc:h2:mem:agendamentosdb`

Usuario H2: `sa`

Senha H2: deixar em branco.

## Endpoints principais

Clientes:

- `GET /clientes`
- `GET /clientes/{id}`
- `POST /clientes`
- `PUT /clientes/{id}`
- `DELETE /clientes/{id}`

Agendamentos:

- `GET /agendamentos`
- `GET /agendamentos/{id}`
- `POST /agendamentos`
- `PUT /agendamentos/{id}`
- `DELETE /agendamentos/{id}`

## Exemplo de uso no PowerShell

Com os dois microservicos rodando:

```powershell
$cliente = Invoke-RestMethod -Method Post -Uri http://localhost:8081/clientes -ContentType 'application/json' -Body '{
  "nome": "Maria Silva",
  "cpf": "12345678901",
  "telefone": "11999990000",
  "email": "maria@email.com"
}'

$data = (Get-Date).AddDays(1).ToString("yyyy-MM-ddTHH:mm:ss")
$body = @{
  clienteId = $cliente.id
  descricaoServico = "Troca de oleo"
  dataHora = $data
  status = "PENDENTE"
} | ConvertTo-Json

Invoke-RestMethod -Method Post -Uri http://localhost:8082/agendamentos -ContentType 'application/json' -Body $body
```

Se `clienteId` nao existir no microservico de clientes, o microservico de agendamentos retorna erro `400`.

## Observacao sobre a URL com `{clienteId}`

`{clienteId}` e apenas um marcador. Troque por um numero real:

```text
http://localhost:8081/clientes/1
```
