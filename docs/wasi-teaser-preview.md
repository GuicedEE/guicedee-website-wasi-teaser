# WebAssembly teaser — prepared, not deployed

Prepared on 15 November 2026 in the isolated `site/wasi-teaser` worktree. The original DevSuite website checkout
contains unrelated pending changes; none of those changes are included here. The user requested preparation without deployment.

## Presentation

- A small, static **IN THE LAB / GuicedEE × WebAssembly** card follows the homepage's three-step introduction.
- A plain **Explore the experiment →** link opens `/labs/webassembly`.
- The page presents the question, three short status columns, and closed-by-default technical notes.
- No hero replacement, announcement banner, popup, animation or new main-navigation item.
- Standalone WASI is the target for portable Java on server and edge hosts. Java runtime and Guice checks passed in
  isolated probes, while a separate component exercised outbound WASI HTTP. Full startup and inbound HTTP remain
  unproven; this is not a supported deployment target or a browser demo.
- Next: test an injected typed REST client and Jackson 3 DTOs, then real JWebMP rendering in the same workflow.
- The experiment repository stays private. The public copy has no link to it and needs no private API or repository access.

The content is generated from `HomePage.java` and `WebAssemblyPage.java`; styling is scoped to `.wasm-*` in `features.css`.
The new page is a lazy Angular route.

## Original preview verification (15 November)

These results apply to the original preview, not the refreshed copy. Java compilation and the generated Angular production build completed. Browser checks passed for:

- Desktop dark/light layouts and 390-pixel mobile layouts without internal horizontal overflow.
- Homepage link, direct-route refresh and keyboard activation with Enter.
- Technical notes starting closed and opening on click.
- External documentation link, including its `noopener noreferrer` attributes.

No browser page errors were observed. Screenshots and the machine-readable check result are in this worktree's
ignored `target/wasi-*.png` and `target/wasi-preview-checks.json`.

## Local build caveats

The existing Maven Angular plugin resolves some GuicedEE 2.4.1 dependencies alongside newer local artifacts.
Its `ObjectMapperBinder` references a removed `ObjectBinderKeys` location. For source generation only, the local
`preview-wasi.pom.xml` explicitly aligns its GuicedEE plugin dependencies and uses the already installed 2.6.0 artifacts.
The repository POM and framework sources were not changed.

The generated npm manifest also selects KaTeX 0.19, outside ngx-markdown's declared peer range. An isolated copy
of the generated project at `target/wasi-preview-app` pins KaTeX to 0.18.10. Strict npm installation and `npm ls`
passed there, and `npm run build-prod` produced the verified browser bundle. No force/legacy-peer-deps flags were used.
The initial generated project's unused `node_modules` junction points to the original checkout; the verified preview
uses its own separate dependency installation under `target/wasi-preview-app`.
These are preview build settings, not a claim that the unmodified repository build is reproducible from a fresh cache.
Reconcile the plugin dependency alignment and KaTeX constraint before production deployment.

The Maven plugin returned success despite its failed npm subprocesses, so Maven's exit status alone was not accepted
as frontend validation. The direct production build passed with existing CommonJS/stylesheet-inlining warnings.
The npm audit reports existing dependency advisories; dependency/security remediation is outside this presentation change.

## Review

The local server uses `target/preview_server.py`, serves the production bundle from `target/wasi-preview-app/dist/jwebmp/browser`,
and binds only to `127.0.0.1:8775`. Open `/home#webassembly-lab` for the card or `/labs/webassembly` for the note.
Restart it with `python target/preview_server.py 8775` if necessary. Browser assertions are in `target/qa_preview.py`.
No image was published, no site was deployed, and repository visibility was not changed.
