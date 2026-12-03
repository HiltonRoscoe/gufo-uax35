package com.hiltonroscoe.gufo.uax35;

import com.hiltonroscoe.gufo.harness.Bundled;
import com.hiltonroscoe.gufo.harness.CitationVocabulary;
import com.hiltonroscoe.gufo.harness.gate.CoverageSpec;
import com.hiltonroscoe.gufo.harness.gate.CqCatalog;
import com.hiltonroscoe.gufo.harness.gate.CqSpec;
import com.hiltonroscoe.gufo.harness.gate.Gate;
import com.hiltonroscoe.gufo.harness.gate.PublicationTransform;
import com.hiltonroscoe.gufo.harness.gate.SupportOntology;
import com.hiltonroscoe.gufo.harness.html.ProvisionExtractor;
import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.ResIterator;
import org.apache.jena.vocabulary.OWL;
import org.apache.jena.vocabulary.RDF;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Spine, identifier module, LDML module, and alignment.
 * The spine files declare no domain class.
 * Citation records are loaded on their own so the reasoned graph does not
 * import the citation vocabulary.
 */
class FoundationalGateTest {

    private static final String NS = "https://hiltonroscoe.com/ns/gufo/uax35#";
    private static final String MARKUP = "https://hiltonroscoe.com/ns/gufo/markup#";
    private static final Path ROOT = Path.of(System.getProperty("project.root", ".")).toAbsolutePath();
    private static final Pattern LEAF = Pattern.compile("isLeaf(?:\\s*>)?\\s+true");
    private static final ProvisionExtractor.Conformance CONFORMANCE =
            "iso".equals("original")
                    ? ProvisionExtractor.Conformance.ISO
                    : ProvisionExtractor.Conformance.RFC_2119;

    @Test
    void spinePassesTheGlobalGate() throws Exception {
        var spine = List.of(
                ROOT.resolve("ontology/foundational.ttl"),
                ROOT.resolve("ontology/foundational-abox.ttl"));
        var files = List.of(
                ROOT.resolve("ontology/foundational.ttl"),
                ROOT.resolve("ontology/foundational-abox.ttl"),
                ROOT.resolve("ontology/identifiers.ttl"),
                ROOT.resolve("ontology/identifiers-abox.ttl"),
                ROOT.resolve("ontology/ldml.ttl"),
                ROOT.resolve("ontology/ldml-abox.ttl"),
                ROOT.resolve("ontology/alignment.ttl"));
        assertEquals(0, PublicationTransform.countSpecQuotes(NS + "specQuote", files));
        assertEquals(0, domainClassCount(spine));

        for (var relative : List.of(
                "ontology/foundational.ttl",
                "ontology/foundational-abox.ttl",
                "ontology/identifiers.ttl",
                "ontology/identifiers-abox.ttl",
                "ontology/ldml.ttl",
                "ontology/ldml-abox.ttl",
                "ontology/alignment.ttl",
                "ontology/references.ttl",
                "ontology/clauses.ttl",
                "ontology/coverage.ttl",
                "cq/foundational-cq.ttl",
                "cq/identifiers-cq.ttl",
                "cq/ldml-cq.ttl")) {
            var text = Files.readString(ROOT.resolve(relative), StandardCharsets.UTF_8);
            assertFalse(text.contains("uax35:Document"), relative);
            assertFalse(text.contains("https://hiltonroscoe.com/ns/gufo/eventb-coverage#"), relative);
        }
        assertFalse(Files.exists(ROOT.resolve("ontology/smoke-test.ttl")));
        for (String development : List.of(
                "locale-syntax",
                "alias-canonicalization",
                "likely-subtags",
                "parent-locales",
                "language-matching")) {
            Path directory = ROOT.resolve("eventb").resolve(development);
            assertTrue(Files.isDirectory(directory), development);
            try (var camille = Files.list(directory)) {
                assertTrue(camille.anyMatch(path -> path.getFileName().toString().endsWith(".camille")), development);
            }
        }
        assertTrue(Files.isRegularFile(ROOT.resolve("eventb/locale-algorithms-coverage.ttl")));
        try (var walk = Files.walk(ROOT.resolve("eventb"))) {
            for (Path path : walk.filter(Files::isRegularFile).toList()) {
                String name = path.getFileName().toString().toLowerCase(Locale.ROOT);
                assertFalse(name.endsWith(".buc") || name.endsWith(".bum") || name.endsWith(".bpr")
                        || name.endsWith(".bps") || name.endsWith(".bpo") || name.endsWith(".bcm")
                        || name.endsWith(".bcc"), path.toString());
            }
        }

        var editions = editionFiles();
        String clauses = Files.readString(ROOT.resolve("ontology/clauses.ttl"), StandardCharsets.UTF_8);
        if (LEAF.matcher(clauses).find()) {
            assertFalse(editions.isEmpty(), "a clause leaf requires a pinned edition in references/");
        }
        String manifest = editionManifest(editions);
        assertEquals(readIfExists(ROOT.resolve("ontology/extracted-manifest.txt")), manifest,
                "ontology/extracted-manifest.txt");
        String provisions = provisionsTable(editions);
        assertEquals(readIfExists(ROOT.resolve("ontology/provisions.tsv")), provisions,
                "ontology/provisions.tsv");

        var cqs = new ArrayList<CqSpec>();
        cqs.addAll(CqCatalog.read(ROOT.resolve("cq/foundational-cq.ttl")));
        cqs.addAll(CqCatalog.read(ROOT.resolve("cq/identifiers-cq.ttl")));
        cqs.addAll(CqCatalog.read(ROOT.resolve("cq/ldml-cq.ttl")));
        var ids = cqs.stream().map(CqSpec::id).toList();
        assertTrue(ids.contains("imports-gufo"), ids.toString());
        assertTrue(ids.contains("imports-markup"), ids.toString());
        assertTrue(ids.contains("en-is-bcp47-and-cldr"), ids.toString());
        assertTrue(ids.contains("root-not-bcp47"), ids.toString());
        assertTrue(ids.contains("structure-value-and-child"), ids.toString());
        var openWorld = cqs.stream().filter(CqSpec::openWorldNegative).map(CqSpec::id).toList();
        assertTrue(openWorld.isEmpty(), "open-world negative does not count: " + openWorld);

        Path markup = ROOT.resolve("..").resolve("gufo-markup").resolve("ontology").resolve("foundational.ttl")
                .normalize();
        assertTrue(Files.isRegularFile(markup),
                "sibling ontology is required and was not found: " + markup);

        var coverage = new CoverageSpec(
                ROOT.resolve("ontology/clauses.ttl"),
                ROOT.resolve("ontology/coverage.ttl"),
                null, null, null,
                ROOT.resolve("ontology/provisions.tsv"));
        var gate = new Gate(NS, files, List.of(
                new SupportOntology(Bundled.GUFO_IRI, Bundled.gufoOntology()),
                new SupportOntology(MARKUP, markup),
                new SupportOntology(NS + "identifiers", ROOT.resolve("ontology/identifiers.ttl")),
                new SupportOntology(NS + "ldml", ROOT.resolve("ontology/ldml.ttl")),
                new SupportOntology(NS + "alignment", ROOT.resolve("ontology/alignment.ttl"))),
                List.of(Bundled.gufoShapes()), cqs, coverage);
        var result = gate.run();
        assertTrue(result.passed(), result.report());
    }

    @Test
    void citationsStayOutsideTheReasonedSpine() throws Exception {
        Path references = ROOT.resolve("ontology/references.ttl");
        String text = Files.readString(references, StandardCharsets.UTF_8);
        assertFalse(text.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/bcp47#>"));
        assertFalse(text.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/xml#>"));
        assertTrue(text.contains("cit:citedEdition"));
        assertTrue(text.contains("cit:modeledBy"));
        assertTrue(text.contains("cit:modeledEdition"));

        Path markup = ROOT.resolve("..").resolve("gufo-markup").resolve("ontology").resolve("foundational.ttl")
                .normalize();
        var gate = new Gate(NS.substring(0, NS.length() - 1) + "/references#", List.of(references), List.of(
                new SupportOntology(Bundled.GUFO_IRI, Bundled.gufoOntology()),
                new SupportOntology(MARKUP, markup),
                new SupportOntology(CitationVocabulary.NAMESPACE, CitationVocabulary.ontologyFile())),
                List.of(Bundled.gufoShapes()), List.of(), null);
        var result = gate.run();
        assertTrue(result.passed(), result.report());
    }

    private static int domainClassCount(List<Path> files) {
        int count = 0;
        for (Path file : files) {
            Model model = ModelFactory.createDefaultModel();
            model.read(file.toUri().toString(), "TTL");
            ResIterator classes = model.listSubjectsWithProperty(RDF.type, OWL.Class);
            while (classes.hasNext()) {
                var resource = classes.next();
                if (resource.isURIResource() && resource.getURI().startsWith(NS)) {
                    count++;
                }
            }
        }
        return count;
    }

    private static List<Path> editionFiles() throws Exception {
        Path references = ROOT.resolve("references");
        if (!Files.isDirectory(references)) {
            return List.of();
        }
        try (var walk = Files.walk(references)) {
            return walk.filter(Files::isRegularFile)
                    .filter(FoundationalGateTest::isEdition)
                    .sorted()
                    .toList();
        }
    }

    private static boolean isEdition(Path file) {
        String name = file.getFileName().toString().toLowerCase(Locale.ROOT);
        return name.endsWith(".html")
                || name.endsWith(".htm")
                || name.endsWith(".xhtml")
                || name.endsWith(".xml")
                || name.endsWith(".txt");
    }

    private static String editionManifest(List<Path> editions) throws Exception {
        var out = new StringBuilder();
        for (Path file : editions) {
            var manifest = extract(file);
            out.append("FILE ").append(ROOT.relativize(file).toString().replace('\\', '/')).append('\n');
            out.append("SECTIONS\n");
            for (var section : manifest.sections()) {
                out.append(section.id()).append('\t')
                        .append(section.parentId() == null ? "" : section.parentId()).append('\t')
                        .append(oneLine(section.title())).append('\n');
            }
            out.append("PRODUCTIONS\n");
            for (var production : manifest.productions()) {
                out.append(production.id()).append('\t')
                        .append(production.name()).append('\t')
                        .append(production.sectionId()).append('\n');
            }
            out.append("PROVISIONS\n");
            out.append(ProvisionExtractor.requirementsTable(manifest));
        }
        return out.toString();
    }

    private static String provisionsTable(List<Path> editions) throws Exception {
        var out = new StringBuilder();
        for (Path file : editions) {
            out.append(ProvisionExtractor.requirementsTable(extract(file)));
        }
        return out.toString();
    }

    private static ProvisionExtractor.Manifest extract(Path file) throws Exception {
        String text = Files.readString(file, StandardCharsets.UTF_8);
        String name = file.getFileName().toString().toLowerCase(Locale.ROOT);
        if (name.endsWith(".txt")) {
            return ProvisionExtractor.extractText(text, CONFORMANCE);
        }
        return ProvisionExtractor.extractHtml(text, CONFORMANCE);
    }

    private static String oneLine(String text) {
        return text.replace('\t', ' ').replace('\n', ' ').replace('\r', ' ');
    }

    private static String readIfExists(Path file) throws Exception {
        if (!Files.isRegularFile(file)) {
            return "";
        }
        return Files.readString(file, StandardCharsets.UTF_8);
    }
}
