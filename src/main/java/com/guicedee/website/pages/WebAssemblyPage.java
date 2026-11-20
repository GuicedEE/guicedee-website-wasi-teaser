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

/** Public research note for the standalone WASI experiment. */
@NgComponent("guicedee-webassembly")
@NgRoutable(path = "labs/webassembly", lazy = true)
public class WebAssemblyPage extends WebsitePage<WebAssemblyPage> implements INgComponent<WebAssemblyPage>
{
    public WebAssemblyPage()
    {
        var article = new WaStack<>();
        article.addClass("wasm-lab-note");
        article.setGap(PageSize.Large);
        getMain().add(article);

        var back = new WaButton<>("← Back to GuicedEE", Variant.Neutral);
        back.setAppearance(Appearance.Plain);
        back.setAsLink("/home#webassembly-lab", "_self", null);
        back.addClass("wasm-back-link");
        article.add(back);

        var header = new WaStack<>();
        header.setGap(PageSize.Small);
        header.add(captionText("GUICEDEE LAB NOTES / EXPERIMENTAL").addClass("wasm-eyebrow"));
        header.add(headingText("h1", "xl", "Portable Java on WASI"));
        header.add(bodyText("Could we run Java application logic on standalone WebAssembly hosts at the server or edge, without a JVM or browser at runtime? That’s what we’re testing with the WebAssembly System Interface (WASI).", "l"));
        article.add(header);

        var status = new DivSimple<>();
        status.addClass("wasm-status-grid");
        status.add(statusItem("VERIFIED", "Java and Guice", "Selected Java runtime checks passed in standalone Wasmtime. An isolated Guice probe exercised real providers, singletons and custom scopes, including cleanup and failure recovery."));
        status.add(statusItem("VERIFIED SEPARATELY", "Outbound HTTP", "A separate Java-compiled WASI component made real GET and POST requests and handled errors, deadlines and resource cleanup. It does not demonstrate an inbound HTTP server."));
        status.add(statusItem("NEXT TO TEST", "An integrated workflow", "Can an injected, typed REST client read a response into Jackson 3 DTOs, run Java application logic, then render real HTML and CSS with JWebMP? Those pieces are not yet validated together on WASI."));
        article.add(status);

        article.add(bodyText("This is research, not a supported GuicedEE deployment target. We have not demonstrated full GuicedEE startup or a full inbound HTTP service on WASI. Browser-side WebAssembly is a separate effort. This page does not run Java or Wasm.", "m").addClass("wasm-boundary"));

        var technical = new WaDetails<>();
        technical.setSummary("Technical notes");
        var notes = new WaStack<>();
        notes.setGap(PageSize.Medium);
        notes.add(bodyText("The Java and Guice checks and the outbound HTTP component are independent experiments, not a benchmark or an end-to-end deployment.", "m"));
        notes.add(bodyText("The HTTP probe is bounded and synchronous. Its validation covered failure handling and cleanup; HTTPS and reactive client integration remain separate checks.", "m"));
        technical.add(notes);
        article.add(technical);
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
