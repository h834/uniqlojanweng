package tt;

import com.facebook.stetho.common.Utf8Charset;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import jh.h;
import jh.w;
import kotlin.jvm.internal.Intrinsics;
import mt.g;
import mt.i;
import mt.k;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import ph.c;
import rt.f;

/* compiled from: GsonRequestBodyConverter.java */
/* loaded from: classes2.dex */
public final class b<T> implements f<T, RequestBody> {

    /* renamed from: c, reason: collision with root package name */
    public static final MediaType f31951c;

    /* renamed from: d, reason: collision with root package name */
    public static final Charset f31952d;

    /* renamed from: a, reason: collision with root package name */
    public final h f31953a;

    /* renamed from: b, reason: collision with root package name */
    public final w<T> f31954b;

    static {
        MediaType.f26047d.getClass();
        f31951c = MediaType.Companion.a("application/json; charset=UTF-8");
        f31952d = Charset.forName(Utf8Charset.NAME);
    }

    public b(h hVar, w<T> wVar) {
        this.f31953a = hVar;
        this.f31954b = wVar;
    }

    @Override // rt.f
    public final RequestBody a(Object obj) {
        g gVar = new g();
        c i10 = this.f31953a.i(new OutputStreamWriter(new mt.h(gVar), f31952d));
        this.f31954b.b(i10, obj);
        i10.close();
        final k content = gVar.a0();
        RequestBody.f26120a.getClass();
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(content, "<this>");
        final MediaType mediaType = f31951c;
        return new RequestBody() { // from class: okhttp3.RequestBody$Companion$toRequestBody$1
            @Override // okhttp3.RequestBody
            public final long a() {
                return content.i();
            }

            @Override // okhttp3.RequestBody
            public final MediaType b() {
                return MediaType.this;
            }

            @Override // okhttp3.RequestBody
            public final void d(@NotNull i sink) {
                Intrinsics.checkNotNullParameter(sink, "sink");
                sink.p(content);
            }
        };
    }
}
