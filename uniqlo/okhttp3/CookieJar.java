package okhttp3;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.b0;

/* compiled from: CookieJar.kt */
@Metadata
/* loaded from: classes2.dex */
public interface CookieJar {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final CookieJar f25999a;

    /* compiled from: CookieJar.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Companion {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f26000a = 0;

        /* compiled from: CookieJar.kt */
        @Metadata
        /* loaded from: classes2.dex */
        public static final class NoCookies implements CookieJar {
            @Override // okhttp3.CookieJar
            public final void a(@NotNull HttpUrl url, @NotNull List<Cookie> cookies) {
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(cookies, "cookies");
            }

            @Override // okhttp3.CookieJar
            @NotNull
            public final b0 b(@NotNull HttpUrl url) {
                Intrinsics.checkNotNullParameter(url, "url");
                return b0.f39229a;
            }
        }

        static {
            new Companion();
        }

        private Companion() {
        }
    }

    static {
        int i10 = Companion.f26000a;
        f25999a = new Companion.NoCookies();
    }

    void a(@NotNull HttpUrl httpUrl, @NotNull List<Cookie> list);

    @NotNull
    b0 b(@NotNull HttpUrl httpUrl);
}
