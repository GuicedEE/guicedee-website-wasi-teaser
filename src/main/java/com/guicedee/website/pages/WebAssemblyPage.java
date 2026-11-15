package com.guicedee.website.pages;

import com.jwebmp.core.base.angular.client.annotations.angular.NgComponent;
import com.jwebmp.core.base.angular.client.annotations.routing.NgRoutable;
import com.jwebmp.core.base.angular.client.services.interfaces.INgComponent;
import com.jwebmp.core.base.html.DivSimple;
import com.jwebmp.webawesome.components.PageSize;
import com.jwebmp.webawesome.components.Variant;
import com.jwebmp.webawesome.components.WaStack;
import com.jwebmp.webawesome.components.button.Appearance;
import com.jwebmp.webawesome.components.button.WaButton;
import com.jwebmp.webawesome.components.details.WaDetails;

/** Public experiment note; the implementation repository remains private. */
@NgComponent("guicedee-webassembly")
@NgRoutable(path = "labs/webassembly", lazy = true)
public class WebAssemblyPage extends WebsitePage<WebAssemblyPage> implements INgComponent<WebAssemblyPage>
{
    public WebAssemblyPage()
    {
        addClass("wasm-lab-page");
        var article = new WaStack<>();
        article.setGap(PageSize.Large);
        getMain().add(article);

        var back = new WaButton<>("← Back to GuicedEE", Variant.Neutral);
        back.setAppearance(Appearance.Plain);
        back.setAsLink("/home", "_self", null);
        back.addClass("wasm-back-link");
        article.add(back);

        var header = new WaStack<>();
        header.setGap(PageSize.Small);
        header.add(captionText("GUICEDEE LAB NOTES / WEBASSEMBLY").addClass("wasm-eyebrow"));
        header.add(headingText("h1", "xl", "A new runtime to explore."));
        header.add(bodyText("Could a GuicedEE service run inside a small WebAssembly sandbox? We're finding out, one working piece at a time.", "l"));
        header.add(bodyText("Early research · Updated 15 November 2026", "s").addClass("wasm-note-date"));
        article.add(header);

        var introduction = new DivSimple<>();
        introduction.addClass("wasm-introduction");
        introduction.add(bodyText("The target is WASI: WebAssembly running on a server or edge runtime. Our first Java probes already run in standalone Wasmtime. The next challenge is making the dependency injection and service lifecycle work there too.", "m"));
        article.add(introduction);

        var status = new DivSimple<>();
        status.addClass("wasm-status-grid");
        status.add(statusItem("RUNNING", "Java in Wasmtime", "Selected reflection, memory management, timers and cooperative concurrency checks pass on Windows and Linux."));
        status.add(statusItem("IN PROGRESS", "Guice compatibility", "The real injector still fails compilation. Missing Java APIs remain; a running Java probe is only the first step."));
        status.add(statusItem("STILL AHEAD", "A complete service", "Full GuicedEE startup and a WASI HTTP request lifecycle have not been demonstrated."));
        article.add(status);

        article.add(bodyText("This is an experiment, not an available deployment target. The JVM and application jlink remain the established paths while this work develops.", "m").addClass("wasm-boundary"));

        var technical = new WaDetails<>();
        technical.setSummary("A little more detail");
        technical.addClass("wasm-technical-notes");
        var notes = new WaStack<>();
        notes.setGap(PageSize.Medium);
        notes.add(bodyText("Java 25 → TeaVM C → wasi-sdk → Wasmtime", "m").addClass("wasm-toolchain"));
        notes.add(bodyText("The latest isolated compatibility profile reduces Guice's missing-API diagnostics from 28 to 17. This is a compiler observation, not a completion percentage. Reflection metadata, futures and parking, and concurrent-map support still need work.", "m"));
        notes.add(bodyText("The concurrency implementations target one host thread with cooperative Java threads. They check lock ownership and reject unsupported blocking waits. Shared-memory threading and interception are not supported by this profile.", "m"));
        notes.add(bodyText("We also looked at GraalVM Web Image. It can compile Java into WebAssembly, but its current JavaScript runtime dependency does not meet this standalone WASI target.", "m"));
        var source = new WaButton<>("About GraalVM Web Image ↗", Variant.Neutral);
        source.setAppearance(Appearance.Plain);
        source.setAsLink("https://www.graalvm.org/dev/reference-manual/web-image/", "_blank", null);
        source.addAttribute("rel", "noopener noreferrer");
        notes.add(source);
        technical.add(notes);
        article.add(technical);

        article.add(bodyText("A small exploration at the edge of the platform. We'll share what the evidence supports.", "s").addClass("wasm-note-date"));
    }

    private DivSimple<?> statusItem(String label, String title, String description)
    {
        var item = new DivSimple<>();
        item.addClass("wasm-status-item");
        item.add(captionText(label).addClass("wasm-eyebrow"));
        item.add(headingText("h2", "m", title));
        item.add(bodyText(description, "s"));
        return item;
    }
}
