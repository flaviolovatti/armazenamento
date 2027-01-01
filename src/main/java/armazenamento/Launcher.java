package armazenamento;

import armazenamento.aries.AriesDemo;
import armazenamento.backup.BackupDemo;
import armazenamento.bloomfilter.BloomFilterDemo;
import armazenamento.btree.BTreeDemo;
import armazenamento.cuckoo.CuckooFilterDemo;
import armazenamento.erasurecoding.ErasureCodingDemo;
import armazenamento.invertedindex.InvertedIndexDemo;
import armazenamento.lsmtree.LsmTreeDemo;
import armazenamento.mvcc.MvccDemo;
import armazenamento.objectstorage.ObjectStorageDemo;
import armazenamento.queryoptimizer.QueryOptimizerDemo;
import armazenamento.sketches.SketchesDemo;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

/**
 * Ponto de entrada único para todos os exemplos, na ordem de estudo.
 *
 * <pre>
 *   Launcher            lista os exemplos
 *   Launcher 3          roda o exemplo pelo número
 *   Launcher mvcc       roda o exemplo pelo id
 * </pre>
 *
 * Os exemplos estão em quatro níveis, e cada nível usa o que o anterior construiu:
 * 1 o motor de armazenamento, 2 transações e consultas, 3 estruturas probabilísticas, 4 guardar em escala sem perder nada.
 * Cada exemplo traz as alternativas lado a lado num pacote só, e cada demo tem o seu próprio {@code main}
 * e pode ser rodada direto pela IDE.
 * Para adicionar um exemplo novo: crie o pacote com a classe {@code XxxDemo} e registre uma linha em {@link #EXAMPLES}.
 */
public final class Launcher {

    @FunctionalInterface
    interface Demo {
        void run(String[] args) throws Exception;
    }

    record Example(String number, String id, String title, String doc, Demo demo) {
    }

    static final List<Example> EXAMPLES = List.of(
            // Nível 1 · O motor de armazenamento
            new Example("01", "btree", "B+tree", "nivel-1/01-btree.html", BTreeDemo::main),
            new Example("02", "lsm-tree", "LSM tree", "nivel-1/02-lsm-tree.html", LsmTreeDemo::main),
            new Example("03", "aries", "WAL e recuperação ARIES", "nivel-1/03-wal-aries-recovery.html", AriesDemo::main),
            // Nível 2 · Transações e consultas
            new Example("04", "mvcc", "MVCC e níveis de isolamento", "nivel-2/04-mvcc-isolation.html", MvccDemo::main),
            new Example("05", "query-optimizer", "Otimizador de consultas (custo, joins, estatísticas)", "nivel-2/05-query-optimizer.html", QueryOptimizerDemo::main),
            new Example("06", "inverted-index", "Índice invertido e busca full-text", "nivel-2/06-inverted-index.html", InvertedIndexDemo::main),
            // Nível 3 · Estruturas probabilísticas
            new Example("07", "bloom-filter", "Bloom filter", "nivel-3/07-bloom-filter.html", BloomFilterDemo::main),
            new Example("08", "cuckoo", "Cuckoo filter", "nivel-3/08-cuckoo-filter.html", CuckooFilterDemo::main),
            new Example("09", "sketches", "HyperLogLog e Count-Min Sketch", "nivel-3/09-hyperloglog-count-min.html", SketchesDemo::main),
            // Nível 4 · Guardar em escala sem perder nada
            new Example("10", "object-storage", "Object storage (estilo S3)", "nivel-4/10-object-storage.html", ObjectStorageDemo::main),
            new Example("11", "erasure-coding", "Erasure coding × replicação", "nivel-4/11-erasure-coding.html", ErasureCodingDemo::main),
            new Example("12", "backup", "Backup e recuperação de desastres", "nivel-4/12-backup-disaster-recovery.html", BackupDemo::main)
    );

    private Launcher() {
    }

    public static void main(String[] args) throws Exception {
        if (args.length == 0) {
            printList();
            return;
        }
        Optional<Example> found = find(args[0]);
        if (found.isEmpty()) {
            System.out.println("Exemplo não encontrado: " + args[0]);
            printList();
            System.exit(1);
        }
        Example e = found.get();
        System.out.printf("▶ %s %s  (página: docs/%s)%n", e.number(), e.title(), e.doc());
        e.demo().run(Arrays.copyOfRange(args, 1, args.length));
    }

    static Optional<Example> find(String key) {
        String k = key.toLowerCase();
        return EXAMPLES.stream()
                .filter(e -> e.number().equals(k) || e.id().equals(k) || String.valueOf(Integer.parseInt(e.number())).equals(k))
                .findFirst();
    }

    private static void printList() {
        System.out.println("Uso: Launcher <número|id>\n");
        for (Example e : EXAMPLES) {
            System.out.printf("  %s  %-20s %s%n", e.number(), e.id(), e.title());
        }
    }
}
