package kj;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import rt.c;
import rt.f;

/* compiled from: RetrofitFactory.kt */
/* loaded from: classes2.dex */
public final class p6 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final c.a f21219a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final f.a f21220b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f21221c;

    /* compiled from: RetrofitFactory.kt */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final OkHttpClient f21222a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f21223b;

        public a(@NotNull OkHttpClient okHttpClient, @NotNull String baseUrl) {
            Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
            Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
            this.f21222a = okHttpClient;
            this.f21223b = baseUrl;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.a(this.f21222a, aVar.f21222a) && Intrinsics.a(this.f21223b, aVar.f21223b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f21223b.hashCode() + (this.f21222a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            return "CacheKey(okHttpClient=" + this.f21222a + ", baseUrl=" + this.f21223b + ")";
        }
    }

    public p6(@NotNull st.g callAdapterFactory, @NotNull tt.a converterFactory) {
        Intrinsics.checkNotNullParameter(callAdapterFactory, "callAdapterFactory");
        Intrinsics.checkNotNullParameter(converterFactory, "converterFactory");
        this.f21219a = callAdapterFactory;
        this.f21220b = converterFactory;
        this.f21221c = new LinkedHashMap();
    }

    @NotNull
    public final rt.a0 a(@NotNull OkHttpClient okHttpClient, @NotNull String baseUrl) {
        rt.a0 a0Var;
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        a aVar = new a(okHttpClient, baseUrl);
        synchronized (aVar) {
            a0Var = (rt.a0) this.f21221c.get(aVar);
            if (a0Var == null) {
                a0Var = b(okHttpClient, baseUrl);
                this.f21221c.put(aVar, a0Var);
            }
        }
        return a0Var;
    }

    public final rt.a0 b(OkHttpClient okHttpClient, String str) {
        List singletonList;
        List emptyList;
        rt.w wVar = rt.w.f30172c;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Objects.requireNonNull(okHttpClient, "client == null");
        Objects.requireNonNull(str, "baseUrl == null");
        HttpUrl.f26028k.getClass();
        HttpUrl c10 = HttpUrl.Companion.c(str);
        if ("".equals(c10.f26035f.get(r3.size() - 1))) {
            c.a aVar = this.f21219a;
            Objects.requireNonNull(aVar, "factory == null");
            arrayList2.add(aVar);
            f.a aVar2 = this.f21220b;
            Objects.requireNonNull(aVar2, "factory == null");
            arrayList.add(aVar2);
            Executor a10 = wVar.a();
            ArrayList arrayList3 = new ArrayList(arrayList2);
            rt.h hVar = new rt.h(a10);
            boolean z10 = wVar.f30173a;
            if (z10) {
                singletonList = Arrays.asList(rt.e.f30074a, hVar);
            } else {
                singletonList = Collections.singletonList(hVar);
            }
            arrayList3.addAll(singletonList);
            ArrayList arrayList4 = new ArrayList(arrayList.size() + 1 + (z10 ? 1 : 0));
            arrayList4.add(new rt.a());
            arrayList4.addAll(arrayList);
            if (z10) {
                emptyList = Collections.singletonList(rt.s.f30129a);
            } else {
                emptyList = Collections.emptyList();
            }
            arrayList4.addAll(emptyList);
            rt.a0 a0Var = new rt.a0(okHttpClient, c10, Collections.unmodifiableList(arrayList4), Collections.unmodifiableList(arrayList3));
            Intrinsics.checkNotNullExpressionValue(a0Var, "build(...)");
            return a0Var;
        }
        throw new IllegalArgumentException("baseUrl must end in /: " + c10);
    }
}
