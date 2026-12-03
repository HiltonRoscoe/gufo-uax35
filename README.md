# gUFO-Unicode Locale Data Markup Language

A gUFO specification ontology. Namespace `https://hiltonroscoe.com/ns/gufo/uax35#`. Turtle prefix `uax35`.

The gate is `com.hiltonroscoe.gufo:gufo-harness`. This repository does not vendor gUFO or the gUFO shapes. `Bundled.gufoOntology()` and `Bundled.gufoShapes()` supply them. Manifest and registry terms are `https://hiltonroscoe.com/ns/gufo/coverage#`, prefix `cov`, from `com.hiltonroscoe.gufo:gufo-coverage`. Clause and coverage individuals stay in this namespace. The spine declares `cov:clauseNumber` and does not import the vocabulary. Glossary generation, content-model automata, and infoset lowering are not part of the harness. Add them here only when this specification needs them.


The pinned edition is CLDR version 49, Unicode Technical Standard #35, dated 2026-10-21, directory `tr35-79`. This edition titles the work “Unicode Common Locale Data & Rules (CLDR)” and states that the former name Unicode Locale Data Markup Language and the acronym LDML remain valid. No separate corrigendum or erratum is in force. Appendix A (Modifications) and Appendix B (Acknowledgments) are parts of the same edition. The undated latest URL is not the pin. All eleven HTML parts are in `references/`. The gate re-extracts each `.html`, `.htm`, `.xhtml`, `.xml`, and `.txt` file there and compares it with `ontology/extracted-manifest.txt` and `ontology/provisions.tsv`. `gufo-harness-html` is already a test dependency. A PDF edition adds `com.hiltonroscoe.gufo:gufo-harness-pdf` and is not part of that comparison.

This claim encodes the Part 1 identifier grammar and the LDML document skeleton. Algorithms that walk locale-data tables stay recorded in the ontology. Their steps are Event-B machines under `eventb/`. Parts 2–9 and the other Part 1 sections are pinned and are not leaves. The map is `docs/clause-map.md`.


```powershell
.\ci\gate.ps1
```

The gate is the OWL 2 DL profile, HermiT consistency and coherence, gUFO SHACL, the competency catalog, and a coverage entry for every leaf. `cq/foundational-cq.ttl` is the question list. A negative is an inconsistency probe or an asserted `owl:disjointWith`. A phase passes only when all of them pass. The sibling checkout `../gufo-markup` supplies the markup import.

Definitions in the Turtle are original wording. `uax35:specQuote` is declared and unused.

When the gate fails, use `skills/ontology-inconsistency-triage/`. Fix a modeling error. Stop when the specification text does not force the reading.


```
references/                    pinned CLDR 49 HTML parts
ontology/foundational.ttl      Phase 1 spine. Imports gUFO and markup. No domain class
ontology/identifiers.ttl       Phase 2 language and locale identifiers
ontology/ldml.ttl              Phase 3 LDML document skeleton
ontology/alignment.ttl         markup:alignsWith, without importing BCP 47 or XML
ontology/references.ttl        citation records, outside the reasoned gate
ontology/clauses.ttl           leaf manifest
ontology/coverage.ttl          one Coverage- entry per leaf
ontology/extracted-manifest.txt
ontology/provisions.tsv
cq/                            competency questions the gate executes
docs/clause-map.md             clause to phase map
eventb/                        Camille developments for the locale algorithms
```

## Event-B

Camille text under `eventb/` is the Event-B source. A Rodin save is not committed. The registry `eventb/locale-algorithms-coverage.ttl` imports the Event-B coverage vocabulary and does not import the locale-identifier modules. The reasoned modules do not name that vocabulary.

Each development is one context, one abstract machine, and one concrete machine that refines it. The context does not extend another context. A witness constant is the edition's enabling condition. The phase variable is the after-state. Where the ontology has no class for that text, the machine introduces the set. No set copies an OWL enumeration, and no event names a class from an ontology this specification does not import. `root` and `und` stay disjoint classes; the conversions assign a phase, they do not put both codes on one individual.

`eventb/locale-syntax/` is case, alphabetical order, separator direction, root and und, a leading script, and removal of a ufield value true. `eventb/alias-canonicalization/` is the Annex C legacy branch, alias match and replacement, the repeat of that replacement, territory choice, rule preprocessing, tlang and key canonicalization, and the macrolanguage replacement. `eventb/likely-subtags/` is Add Likely Subtags and both Remove Likely Subtags orders. `eventb/parent-locales/` is one truncation step, an explicit parent, the nonlikely-script parent, and a component parent. `eventb/language-matching/` is maximization unless the desired language is und, the per-field distance, star and oneway rows, match-variable expansion, and adoption of a strictly closer pair.

A tfield value true has no single after-state: the canonical-syntax section removes it and Annex C keeps it. Demotion, the match threshold, geographic closeness, script-distance scaling, the optional fallback lookup, the likely-subtag error report, and the choice to keep iw, in, and yi are implementation-defined. Those sentences are recorded. Grammars, validity files, and element catalogs name no event, so they stay out of Event-B. The cycle-free parent graph and the requirement that truncation reach root are constraints on the data, not events.

The spine declares no domain class. Domain classes start in `ontology/identifiers.ttl`. For each construct that also exists in another ontology, the module comment records import, subclass, alignment, citation, or a shared third ontology before the axiom. Modules of this specification import one another. They do not add classes to another specification's namespace.

A normative production is encoded, or recorded with a rationale that names an expressivity limit. Parts 2–9 are pinned and are not leaves of this claim.
