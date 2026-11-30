# Verificação manual do PostgreSQL

O fluxo foi conferido no AssistOS com dados fictícios. Após reiniciar o programa, foi possível buscar o cliente pelo ID e recuperar a ordem pelo protocolo com o status `EM_ANALISE`. Com o programa encerrado, o pgAdmin também mostrou o aparelho, o status atualizado e o cliente vinculado à ordem.

Para repetir a conferência, substitua o marcador pelo protocolo de uma ordem de teste. O `JOIN` usa o identificador do cliente salvo na ordem para encontrar seu nome no cadastro.

```sql
SELECT ordens.aparelho, ordens.status, clientes.nome
FROM ordens
JOIN clientes ON clientes.id = ordens.cliente_id
WHERE ordens.protocolo = '<protocolo da ordem de teste>';
```
