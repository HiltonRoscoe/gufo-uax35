# Clause-to-phase map

Unicode Technical Standard #35, CLDR version 49, dated 2026-10-21, directory `tr35-79`. This edition titles the work “Unicode Common Locale Data & Rules (CLDR)” and states that the former name Unicode Locale Data Markup Language and the acronym LDML remain valid. The repository description uses that former name. No separate corrigendum or erratum is in force. Appendix A (Modifications) and Appendix B (Acknowledgments) are parts of this same dated edition.

The undated latest URL `https://www.unicode.org/reports/tr35/` is not the pin. Each part below is the “This Version” file of directory `tr35-79`, copied under `references/`.

| Part | Pinned file | This Version |
|---|---|---|
| Part 1 Core | `references/tr35.html` | `https://www.unicode.org/reports/tr35/tr35-79/tr35.html` |
| Part 2 General | `references/tr35-general.html` | `https://www.unicode.org/reports/tr35/tr35-79/tr35-general.html` |
| Part 3 Numbers | `references/tr35-numbers.html` | `https://www.unicode.org/reports/tr35/tr35-79/tr35-numbers.html` |
| Part 4 Dates | `references/tr35-dates.html` | `https://www.unicode.org/reports/tr35/tr35-79/tr35-dates.html` |
| Part 5 Collation | `references/tr35-collation.html` | `https://www.unicode.org/reports/tr35/tr35-79/tr35-collation.html` |
| Part 6 Supplemental | `references/tr35-info.html` | `https://www.unicode.org/reports/tr35/tr35-79/tr35-info.html` |
| Part 7 Keyboards | `references/tr35-keyboards.html` | `https://www.unicode.org/reports/tr35/tr35-79/tr35-keyboards.html` |
| Part 8 Person Names | `references/tr35-personNames.html` | `https://www.unicode.org/reports/tr35/tr35-79/tr35-personNames.html` |
| Part 9 Message Format | `references/tr35-messageFormat.html` | `https://www.unicode.org/reports/tr35/tr35-79/tr35-messageFormat.html` |
| Appendix A Modifications | `references/tr35-modifications.html` | `https://www.unicode.org/reports/tr35/tr35-79/tr35-modifications.html` |
| Appendix B Acknowledgments | `references/tr35-acknowledgments.html` | `https://www.unicode.org/reports/tr35/tr35-79/tr35-acknowledgments.html` |

This claim encodes the Part 1 identifier grammar and the LDML document skeleton, and it records the Part 1 algorithms that walk locale-data tables. Parts 2–9, the appendices, and every other Part 1 section are pinned and extracted. They are not leaves of this claim. The gate checks the leaves in `ontology/clauses.ttl`, not every HTML heading.

The extractor’s section id for “XML Format” is `$maghreb`. That is the last `id` before the heading. The clause number is that id. The local name of the clause individual does not contain `$`.

## Reference rows

Written before any axiom. The spine imports only gUFO and `https://hiltonroscoe.com/ns/gufo/markup#`. Those two imports are not rows. `markup:alignsWith` is not redeclared. A reasoned module does not import `https://hiltonroscoe.com/ns/gufo/citation#`. Citation individuals live in `ontology/references.ttl`, which is not in the domain gate file list.

| Construct | Relation | Cited edition, as this standard names it | Where it is written |
|---|---|---|---|
| gUFO | Import | — | Every reasoned module |
| markup | Import | — | The spine. Publication, formal language, constraint, and alignsWith |
| BCP 47 language tag | Alignment, not subclass, not import | `https://www.rfc-editor.org/rfc/bcp/bcp47.txt` | `alignment.ttl` uses `markup:alignsWith` to `https://hiltonroscoe.com/ns/gufo/bcp47#LanguageTag`. Modeled edition: “RFC 5646 (September 2009) and RFC 4647 (September 2006) are the subject editions and together are BCP 47.” A BCP 47 language tag may contain an extlang or be an irregular grandfathered tag. A Unicode locale identifier may not. `root` and underscore are not BCP 47. Some identifiers, such as `en`, are both a Unicode BCP 47 locale identifier and a Unicode CLDR locale identifier. Those two classes are not disjoint. |
| XML document and element | Alignment, not subclass, not import | `https://www.w3.org/TR/REC-xml/` | `LdmlDocument` aligns with `https://hiltonroscoe.com/ns/gufo/xml#Document`. `LdmlElement` aligns with `https://hiltonroscoe.com/ns/gufo/xml#Element`. Modeled edition: “XML 1.0 (Fifth Edition, 26 November 2008).” An XML element may carry a value attribute and child elements together. An LDML structure element must not. |
| Namespaces in XML | Citation, not import | `https://www.w3.org/TR/REC-xml-names/` | The special element carries a namespace name. This ontology declares no namespace class. Modeled edition: “Namespaces in XML 1.0 (Third Edition, 8 December 2009).” |
| XPath 1.0 | Citation, not import | `https://www.w3.org/TR/xpath/` | The uniqueness of a content path is not an OWL axiom. No path class is declared, so nothing aligns with `https://hiltonroscoe.com/ns/gufo/xpath10#Expression`. Modeled edition: “XPath 1.0, W3C Recommendation 16 November 1999.” |
| UAX #15 | Citation, not import | `https://www.unicode.org/reports/tr41/#UAX15` | The body points at the latest-version table, not revision 58. No normalization-form class is declared. Modeled edition: “UAX #15 revision 58, 2026-08-12, Unicode 18.0.0.” |
| XML Schema | Citation, not import | `W3C XML Schema` at `https://www.w3.org/XML/Schema` | The bibliographic entry names no part. Two records, neither imported. Datatypes modeled edition: “W3C XML Schema Definition Language (XSD) 1.1 Part 2: Datatypes, W3C Recommendation 5 April 2012.” Structures modeled edition: “W3C XML Schema Definition Language (XSD) 1.1 Part 1: Structures, W3C Recommendation 5 April 2012.” |
| Unicode Standard | Citation, no ontology import | Version 13.0.0 (2020), as the references table names it | `references.ttl`. This pin does not “correct” that entry to a later Unicode version. |
| DUCET / UTS #10 | Citation, no modeled ontology | `https://www.unicode.org/reports/tr10/#Default_Unicode_Collation_Element_Table` | `gufo-uax10` is an empty repository. No `modeledBy`. |
| UTS #18 | Citation, no modeled ontology | `https://www.unicode.org/reports/tr41/#UTS18` | `gufo-uax18` is an empty repository. No `modeledBy`. |
| RFC 6067 and RFC 6497 | Citation, not import | `https://www.ietf.org/rfc/rfc6067.txt` and `https://www.ietf.org/rfc/rfc6497.txt` | `ukey` and `tkey` are this standard’s own productions. `ukey` is narrower than RFC 6067. No class is declared in an RFC namespace. |
| ISO 639, ISO 3166, ISO 4217, ISO 8601, ISO 15924, ISO 1000, UN M.49, Olson/TZ | Citation, no ontology | The references-table entries | Subtag and code value spaces. Not imports. |
| UAX #41 | Citation, no ontology | `https://www.unicode.org/reports/tr41/` | The indirection the body uses for UAX #15 and UTS #18. |

No module imports `https://hiltonroscoe.com/ns/gufo/grove#`, `https://hiltonroscoe.com/ns/gufo/xdm#`, `https://hiltonroscoe.com/ns/gufo/xpath-functions#`, or `https://hiltonroscoe.com/ns/gufo/serialization#`. None of those classes are declared here.

## Phases

| Phase | Module | What it adds |
|---|---|---|
| P1 | `ontology/foundational.ttl` | Spine. No domain class. |
| P2 | `ontology/identifiers.ttl` | Locale-data language, conformance claim, language and locale identifiers, subtags, extensions. |
| P3 | `ontology/ldml.ttl` | LDML document, elements, identity, alias, special, and the `ldml` content model. |
| — | `ontology/alignment.ttl` | `markup:alignsWith` only. Imports this spine, not BCP 47 and not XML. |
| — | `ontology/references.ttl` | Citation individuals. Not in the reasoned gate file list. |

## Leaves

A section that has child sections is still a leaf when its opening states the rule this phase encodes. The clause map says so here. Other headings are not leaves.

| Clause id | Phase | Status | Addressed by | Limit, when recorded |
|---|---|---|---|---|
| `conformance` | P2 | encoded | `SpecificationConformance` | UAX35-C1 is the claim. The note in this section replaces UAX35-C2. C2 is not a second current constraint. |
| `what-is-a-locale` | P2 | encoded | `UnicodeLocaleIdentifier` | A locale, in this model, is the identifier. There is no second Locale class. |
| `ebnf` | P2 | recorded | — | Bounded repetition, spaces inside brackets, and hex escapes are operators of the grammar notation. They are not classes of locale identifiers. |
| `unicode-language-identifier` | P2 | encoded | `UnicodeLanguageIdentifier` | Duplicate-variant well-formedness and subtag character length are a sequence and a numeric pattern. OWL 2 DL does not state them. `root` is a language subtag. A script may occur with no language subtag. |
| `unicode-locale-identifier` | P2 | encoded | `UnicodeLocaleIdentifier` | One `u`, one `t`, and one `x` extension. Extension order, and two different other-singletons, are a sequence. The canonical-syntax child is its own recorded leaf. |
| `canonical-unicode-locale-identifiers` | P2 | recorded | — | Case, separator, and alphabetical subtag order are string functions. Alias removal is the Annex C walk. OWL 2 DL does not compute that rewrite. |
| `bcp-47-conformance` | P2 | encoded | `UnicodeBcp47LocaleIdentifier` | No extlang, no grandfathered tag, no initial `x`. Underscore, `root`, and a leading script are outside this class. The conversion child is its own recorded leaf. |
| `bcp-47-language-tag-conversion` | P2 | recorded | — | Conversion is the Annex C rewrite, then separator and `root` substitution. The example tables under this heading are not separate leaves. |
| `annex-c-localeid-canonicalization` | P2 | recorded | — | Alias rules, likely subtags, and the multimap walk are a procedure over supplemental data. The numbered children of this annex are not separate leaves. |
| `validity-data` | P2 | recorded | — | Whether a subtag is known and stable is a lookup in `common/validity`. The REQUIRED token the extractor reports is the DTD attribute default on `id` and `idStatus`. OWL 2 DL does not test a subtag against that file. |
| `u-extension-data-files` | P2 | recorded | — | Valid `u`-extension keys and types are name attributes in `common/bcp47`. The REQUIRED token the extractor reports is the DTD attribute default on `key`. `ukey`/`tkey` disjointness is encoded on the locale-identifier leaf, not here. |
| `likely-subtags` | P2 | recorded | — | Add Likely Subtags reads `likelySubtag` pairs and rewrites an identifier. The REQUIRED token the extractor reports is the DTD attribute default on `from` and `to`. |
| `parent-locales` | P2 | recorded | — | Parent lookup reads `parentLocale` rows. The same extractor id also labels the Part 6 heading. The REQUIRED token the extractor reports is the DTD attribute default on `parent`. The chain is a procedure over that table. |
| `language-matching` | P2 | recorded | — | Matching walks `languageMatch` rules, match variables, and paradigm locales. The REQUIRED token the extractor reports is the DTD attribute default on `languageMatches`. |
| `$maghreb` | P3 | encoded | `LdmlDocument` | The value-attribute prohibition is the structure-element axiom. Equality of a file name with the identity, and uniqueness of an XPath to content, are string relations. OWL 2 DL does not state them. |
| `identity-elements` | P3 | encoded | `IdentityElement` | The element is an alias, or it is a description with one version and one language. The “known, stable locale identifier” check is the recorded `validity-data` leaf. |
| `element-alias` | P3 | encoded | `AliasElement` | `source` is required. `path` is optional. The REQUIRED token the extractor reports is the DTD attribute default on `source`. |
| `element-special` | P3 | encoded | `SpecialElement` | The namespace name is required. The sample-special child is its own recorded leaf. |
| `sample-special-elements` | P3 | recorded | — | This section states that the listed elements are not part of the specification. They are examples owned by other organizations. This ontology declares no class for them. |

`ontology/clauses.ttl` is this leaf list. `ontology/coverage.ttl` has one `Coverage-` entry per leaf.
