package y7;

import android.webkit.CookieManager;
import dr.h;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CookieDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class d implements a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final CookieManager f36718a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final k7.b f36719b;

    public d(@NotNull CookieManager cookieManager, @NotNull k7.b endpoint) {
        Intrinsics.checkNotNullParameter(cookieManager, "cookieManager");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        this.f36718a = cookieManager;
        this.f36719b = endpoint;
    }

    @Override // y7.a
    @NotNull
    public final h a() {
        h hVar = new h(new o7.b(this, 1));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // y7.a
    @NotNull
    public final h b(@NotNull List urls, @NotNull ArrayList values) {
        Intrinsics.checkNotNullParameter(urls, "urls");
        Intrinsics.checkNotNullParameter(values, "values");
        h hVar = new h(new c(values, this, urls));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // y7.a
    @NotNull
    public final h f(@NotNull final String url, @NotNull final String value) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(value, "value");
        h hVar = new h(new yq.a() { // from class: y7.b
            @Override // yq.a
            public final void run() {
                d this$0 = d.this;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                String url2 = url;
                Intrinsics.checkNotNullParameter(url2, "$url");
                String value2 = value;
                Intrinsics.checkNotNullParameter(value2, "$value");
                this$0.f36718a.setCookie(url2, value2);
                this$0.f36718a.flush();
            }
        });
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }
}
