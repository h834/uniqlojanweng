package okhttp3.internal.cache;

import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.n;
import okhttp3.CacheControl;
import okhttp3.Headers;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.http.DatesKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: CacheStrategy.kt */
@Metadata
/* loaded from: classes2.dex */
public final class CacheStrategy {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public static final Companion f26177c = new Companion(0);

    /* renamed from: a, reason: collision with root package name */
    public final Request f26178a;

    /* renamed from: b, reason: collision with root package name */
    public final Response f26179b;

    /* compiled from: CacheStrategy.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i10) {
            this();
        }

        public static boolean a(@NotNull Request request, @NotNull Response response) {
            Intrinsics.checkNotNullParameter(response, "response");
            Intrinsics.checkNotNullParameter(request, "request");
            int i10 = response.f26130d;
            if (i10 != 200 && i10 != 410 && i10 != 414 && i10 != 501 && i10 != 203 && i10 != 204) {
                if (i10 != 307) {
                    if (i10 != 308 && i10 != 404 && i10 != 405) {
                        switch (i10) {
                            case 300:
                            case 301:
                                break;
                            case 302:
                                break;
                            default:
                                return false;
                        }
                    }
                }
                if (Response.h(response, "Expires") == null && response.a().f25931c == -1 && !response.a().f25934f && !response.a().f25933e) {
                    return false;
                }
            }
            if (response.a().f25930b) {
                return false;
            }
            CacheControl cacheControl = request.f26114f;
            if (cacheControl == null) {
                CacheControl.f25928n.getClass();
                cacheControl = CacheControl.Companion.b(request.f26111c);
                request.f26114f = cacheControl;
            }
            if (cacheControl.f25930b) {
                return false;
            }
            return true;
        }
    }

    /* compiled from: CacheStrategy.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Factory {

        /* renamed from: a, reason: collision with root package name */
        public final long f26180a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public final Request f26181b;

        /* renamed from: c, reason: collision with root package name */
        public final Response f26182c;

        /* renamed from: d, reason: collision with root package name */
        public final Date f26183d;

        /* renamed from: e, reason: collision with root package name */
        public final String f26184e;

        /* renamed from: f, reason: collision with root package name */
        public final Date f26185f;

        /* renamed from: g, reason: collision with root package name */
        public final String f26186g;
        public final Date h;

        /* renamed from: i, reason: collision with root package name */
        public final long f26187i;

        /* renamed from: j, reason: collision with root package name */
        public final long f26188j;

        /* renamed from: k, reason: collision with root package name */
        public final String f26189k;

        /* renamed from: l, reason: collision with root package name */
        public final int f26190l;

        public Factory(long j10, @NotNull Request request, Response response) {
            Intrinsics.checkNotNullParameter(request, "request");
            this.f26180a = j10;
            this.f26181b = request;
            this.f26182c = response;
            this.f26190l = -1;
            if (response != null) {
                this.f26187i = response.f26137s;
                this.f26188j = response.f26138t;
                Headers headers = response.f26132f;
                int length = headers.f26026a.length / 2;
                int i10 = 0;
                while (i10 < length) {
                    int i11 = i10 + 1;
                    String h = headers.h(i10);
                    String m4 = headers.m(i10);
                    if (n.j(h, "Date", true)) {
                        this.f26183d = DatesKt.a(m4);
                        this.f26184e = m4;
                    } else if (n.j(h, "Expires", true)) {
                        this.h = DatesKt.a(m4);
                    } else if (n.j(h, "Last-Modified", true)) {
                        this.f26185f = DatesKt.a(m4);
                        this.f26186g = m4;
                    } else if (n.j(h, "ETag", true)) {
                        this.f26189k = m4;
                    } else if (n.j(h, "Age", true)) {
                        this.f26190l = Util.y(-1, m4);
                    }
                    i10 = i11;
                }
            }
        }
    }

    public CacheStrategy(Request request, Response response) {
        this.f26178a = request;
        this.f26179b = response;
    }
}
