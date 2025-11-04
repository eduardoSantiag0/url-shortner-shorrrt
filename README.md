# 🔗 Shorrrt — URL Shortener com Cache
![Spring](https://img.shields.io/badge/Spring-6DB33F?style=for-the-badge&logo=spring&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-316192?style=for-the-badge&logo=postgresql&logoColor=white)
![Redis](https://img.shields.io/badge/Redis-%23DD0031.svg?style=for-the-badge&logo=redis&logoColor=white)
![Docker Compose](https://img.shields.io/badge/Docker%20Compose-2496ED?style=for-the-badge&logo=docker&logoColor=white)

Shorrrt é um encurtador de URLs, com o objetivo de estudo e boas práticas.


### Fluxo de funcionamento

1. Uma URL longa é enviada ao endpoint /create-url.
2. O sistema verifica se ela já existe no banco:
   - Se sim → incrementa o contador.
    - Se não → gera um código curto com EncoderService.

3. Quando a URL encurtada é acessada:
   - O sistema verifica o Redis.
   - Se encontrada → retorna a URL original (cache hit).
   - Se não → busca no banco, incrementa os cliques e, se for popular (≥3), adiciona ao cache.


### Endpoints
| Método | Endpoint                     | Descrição                       |
| :----: | :--------------------------- | :------------------------------ |
| `POST` | `/api/v1/shorrrt/create-url` | Cria uma nova URL encurtada     |
|  `GET` | `/api/v1/shorrrt/{shortUrl}` | Redireciona para a URL original |
|  `GET` | `/api/v1/shorrrt/all`        | Lista todas as URLs cadastradas |

