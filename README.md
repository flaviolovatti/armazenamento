# Caderno de Armazenamento

Este é um dos cadernos de estudo da [Trilha dos cadernos](https://flaviolovatti.github.io/), que diz por onde começar e onde um continua o outro.

Como o dado fica guardado, em quatro níveis: o motor de armazenamento, transações e consultas, estruturas probabilísticas e guardar em escala sem perder nada, em Java puro e sem dependências. Cada exemplo tem:

- uma **demo executável** (`XxxDemo.java`) que roda as alternativas lado a lado e **falha** se qualquer afirmação dela deixar de valer;
- uma **página em `docs/`** com simulador interativo, diagramas, limites da técnica, técnicas vizinhas e perguntas de entrevista.

As páginas trazem cópias dos trechos marcados com `// <region>` nos arquivos Java, e o `scripts/check_docs.py` confere que as cópias continuam iguais ao código. Não há JUnit: a própria demo é o teste.

## Os quatro níveis

Estude na ordem: cada nível usa o que o anterior construiu. O [índice](https://flaviolovatti.github.io/armazenamento/) mostra o que você domina ao fim de cada nível e guarda, no seu navegador, quais exemplos você já estudou.

1. **O motor de armazenamento**: como o banco guarda a linha: atualizar no lugar numa árvore de páginas ou anexar num log e compactar depois, e o registro que deixa voltar depois de um crash.
2. **Transações e consultas**: com o dado no disco, muita gente lê e escreve ao mesmo tempo e pergunta coisas difíceis: versões para não travar, um planejador que escolhe como buscar e um índice para texto.
3. **Estruturas probabilísticas**: responder "com certeza não", "quantos distintos" e "quantas vezes" com poucos bytes, trocando exatidão por memória numa taxa que você escolhe.
4. **Guardar em escala sem perder nada**: bytes por nome em muitas máquinas, durabilidade sem triplicar o espaço e a cópia que sobrevive ao DELETE errado, à região que cai e ao ransomware.

Antes deste caderno, ajuda o [Repository](https://flaviolovatti.github.io/design-pattern-learning/architecture/24-repository.html), a interface que esconde da aplicação tudo o que este caderno mostra por dentro. Depois dele, vêm o [armazenamento colunar](https://flaviolovatti.github.io/processamento-de-dados/nivel-2/03-columnar-storage.html) e o [CDC](https://flaviolovatti.github.io/processamento-de-dados/nivel-3/05-change-data-capture.html), com o dado indo para análise, e a [replicação com quórum](https://flaviolovatti.github.io/system-design-learning/partitioning/10-quorum-replication.html) e o [sharding](https://flaviolovatti.github.io/system-design-learning/partitioning/29-sharding.html), com o dado em muitas máquinas.

## Como rodar

Requer JDK 25 ou mais recente. Não é preciso instalar o Maven: o wrapper (`./mvnw`) baixa a versão certa na primeira execução.

```bash
./mvnw -q compile exec:java                         # lista os exemplos
./mvnw -q compile exec:java -Dexec.args=3           # roda pelo número
./mvnw -q compile exec:java -Dexec.args=mvcc        # ou pelo id
```

Ou gere o jar uma vez e rode direto:

```bash
./mvnw -q package
java -jar target/armazenamento-1.0-SNAPSHOT.jar backup
```

Na IDE, abra a pasta como projeto Maven (pelo `pom.xml`) e rode o `main` de qualquer `XxxDemo`. A saída das demos é em UTF-8; se os acentos saírem quebrados no terminal, rode com `-Dstdout.encoding=UTF-8`.

## Conferindo as páginas

As páginas são HTML estático, e os trechos de código e as saídas que elas mostram são cópias. Um script confere que elas continuam em dia com o código e entre si (Launcher, navegação, índice, README, links, regiões de código e saídas das demos):

```bash
python3 scripts/check_docs.py              # conferências estáticas
python3 scripts/check_docs.py --run        # também compila e compara as saídas mostradas com as das demos
python3 scripts/check_docs.py --siblings   # também os links para os outros cadernos, clonados ao lado
scripts/run_all.sh                         # roda todas as demos e falha se alguma der erro
```

O GitHub Actions (`.github/workflows/check.yml`) roda, a cada push, o `run_all.sh` e o `check_docs.py --run`. O `--siblings` precisa dos outros cadernos clonados ao lado e fica para rodar localmente.

## Exemplos

| # | Exemplo | Nível | Cenário | Código | Página |
|---|---|---|---|---|---|
| 01 | B+tree | 1 · Motor | Um índice em páginas de 8 KB que cresce com splits | `btree` | [página](docs/nivel-1/01-btree.html) |
| 02 | LSM tree | 1 · Motor | Um motor de armazenamento com WAL, memtable e SSTables que compactam | `lsmtree` | [página](docs/nivel-1/02-lsm-tree.html) |
| 03 | WAL e recuperação ARIES | 1 · Motor | Um banco que se recupera de 40 crashes pelo WAL | `aries` | [página](docs/nivel-1/03-wal-aries-recovery.html) |
| 04 | MVCC e níveis de isolamento | 2 · Transações e consultas | As anomalias de cada nível de isolamento sobre versões de linhas | `mvcc` | [página](docs/nivel-2/04-mvcc-isolation.html) |
| 05 | Otimizador de consultas (custo, joins, estatísticas) | 2 · Transações e consultas | Uma consulta SQL transformada em plano pelo custo estimado | `queryoptimizer` | [página](docs/nivel-2/05-query-optimizer.html) |
| 06 | Índice invertido e busca full-text | 2 · Transações e consultas | Uma busca full-text com análise de texto e ranking | `invertedindex` | [página](docs/nivel-2/06-inverted-index.html) |
| 07 | Bloom filter | 3 · Probabilísticas | Consultas "com certeza não" que poupam o disco | `bloomfilter` | [página](docs/nivel-3/07-bloom-filter.html) |
| 08 | Cuckoo filter | 3 · Probabilísticas | Um filtro de pertinência que aceita remoção | `cuckoo` | [página](docs/nivel-3/08-cuckoo-filter.html) |
| 09 | HyperLogLog e Count-Min Sketch | 3 · Probabilísticas | Distintos e frequências em memória fixa sobre um fluxo grande | `sketches` | [página](docs/nivel-3/09-hyperloglog-count-min.html) |
| 10 | Object storage (estilo S3) | 4 · Em escala | Objetos guardados como metadados e chunks imutáveis | `objectstorage` | [página](docs/nivel-4/10-object-storage.html) |
| 11 | Erasure coding × replicação | 4 · Em escala | Dados protegidos com Reed-Solomon em vez de três cópias | `erasurecoding` | [página](docs/nivel-4/11-erasure-coding.html) |
| 12 | Backup e recuperação de desastres | 4 · Em escala | Um DELETE, um ransomware e uma corrupção silenciosa, com RPO e RTO medidos | `backup` | [página](docs/nivel-4/12-backup-disaster-recovery.html) |

O código de cada exemplo fica em `src/main/java/armazenamento/<pacote>`.

## Origem

Os doze exemplos vieram do [system-design-learning](https://github.com/flaviolovatti/system-design-learning), na reorganização por tema (antes 30, 18, 88, 21, 90, 39, 17, 89, 23, 58, 40 e 66).
