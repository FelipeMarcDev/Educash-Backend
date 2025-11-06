# EduCash — Endpoints (extraídos dos Controllers)

**Base URL:** `/api`  
**Formato:** JSON (`Content-Type: application/json`)  
> Observação: status abaixo são os de sucesso definidos nos controllers via `@ResponseStatus`.

## Usuários
- POST /api/usuarios → 201
- GET  /api/usuarios/{id} → 200
- GET  /api/usuarios → 200
- PUT  /api/usuarios/{id} → 200
- DELETE /api/usuarios/{id} → 204

## Telefones
- POST /api/telefones → 201
- GET  /api/telefones/{id} → 200
- GET  /api/telefones → 200
- PUT  /api/telefones/{id} → 200
- DELETE /api/telefones/{id} → 204

## Ganhos
- POST /api/ganhos → 201
- GET  /api/ganhos/{id} → 200
- GET  /api/ganhos → 200
- PUT  /api/ganhos/{id} → 200
- DELETE /api/ganhos/{id} → 204

## Gastos
- POST /api/gastos → 201
- GET  /api/gastos/{id} → 200
- GET  /api/gastos → 200
- PUT  /api/gastos/{id} → 200
- DELETE /api/gastos/{id} → 204

## Metas
- POST /api/metas → 201
- GET  /api/metas/{id} → 200
- GET  /api/metas → 200
- PUT  /api/metas/{id} → 200
- DELETE /api/metas/{id} → 204

## Grupos
- POST /api/grupos → 201
- GET  /api/grupos/{id} → 200
- GET  /api/grupos → 200
- PUT  /api/grupos/{id} → 200
- DELETE /api/grupos/{id} → 204

## Participantes de Grupo
- POST /api/grupos-participantes → 201
- GET  /api/grupos-participantes → 200
- GET  /api/grupos-participantes/{idGrupo}/{idUsuario} → 200
- PUT  /api/grupos-participantes/{idGrupo}/{idUsuario} → 200
- DELETE /api/grupos-participantes/{idGrupo}/{idUsuario} → 204
