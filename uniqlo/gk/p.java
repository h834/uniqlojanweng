package gk;

import com.facebook.stetho.server.http.HttpStatus;
import com.fastretailing.data.common.ApiException;
import com.fastretailing.data.common.QueueItException;
import com.fastretailing.data.common.SpaException;
import com.google.gson.JsonSyntaxException;
import com.uniqlo.ja.catalogue.screen.common.NetworkNotAvailableException;
import gk.o;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.l0;

/* compiled from: Failure.kt */
/* loaded from: classes2.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final Map<Integer, Function1<String, o.a>> f14855a = l0.f(new Pair(401, f.f14863a), new Pair(Integer.valueOf(HttpStatus.HTTP_NOT_FOUND), g.f14864a), new Pair(422, h.f14865a), new Pair(429, i.f14866a), new Pair(433, j.f14867a));

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Map<Integer, Function1<String, o.a>> f14856b = l0.f(new Pair(401, a.f14858a), new Pair(Integer.valueOf(HttpStatus.HTTP_NOT_FOUND), b.f14859a), new Pair(422, c.f14860a), new Pair(429, d.f14861a), new Pair(433, e.f14862a));

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public static final Map<Integer, o.a> f14857c;

    /* compiled from: Failure.kt */
    /* loaded from: classes2.dex */
    public static final class a extends ms.j implements Function1<String, o.a> {

        /* renamed from: a, reason: collision with root package name */
        public static final a f14858a = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final o.a invoke(String str) {
            if (Intrinsics.a(str, "#C-0002-0401")) {
                return o.a.EC_TOKEN_EXPIRED;
            }
            return null;
        }
    }

    /* compiled from: Failure.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function1<String, o.a> {

        /* renamed from: a, reason: collision with root package name */
        public static final b f14859a = new b();

        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final o.a invoke(String str) {
            String str2 = str;
            if (Intrinsics.a(str2, "#C-0002-0404")) {
                return o.a.SCAN;
            }
            if (Intrinsics.a(str2, "#C-0000-0404")) {
                return o.a.SCAN;
            }
            return null;
        }
    }

    /* compiled from: Failure.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function1<String, o.a> {

        /* renamed from: a, reason: collision with root package name */
        public static final c f14860a = new c();

        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final o.a invoke(String str) {
            if (Intrinsics.a(str, "#C-0001-0422")) {
                return o.a.BASKET_EXCEED_LIMIT;
            }
            return null;
        }
    }

    /* compiled from: Failure.kt */
    /* loaded from: classes2.dex */
    public static final class d extends ms.j implements Function1<String, o.a> {

        /* renamed from: a, reason: collision with root package name */
        public static final d f14861a = new d();

        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final o.a invoke(String str) {
            if (Intrinsics.a(str, "#C-0000-0429")) {
                return o.a.ACCESS_RESTRICTION;
            }
            return null;
        }
    }

    /* compiled from: Failure.kt */
    /* loaded from: classes2.dex */
    public static final class e extends ms.j implements Function1<String, o.a> {

        /* renamed from: a, reason: collision with root package name */
        public static final e f14862a = new e();

        public e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final o.a invoke(String str) {
            if (Intrinsics.a(str, "#C-0000-0433")) {
                return o.a.ALTERATION_DISABLED;
            }
            return null;
        }
    }

    /* compiled from: Failure.kt */
    /* loaded from: classes2.dex */
    public static final class f extends ms.j implements Function1<String, o.a> {

        /* renamed from: a, reason: collision with root package name */
        public static final f f14863a = new f();

        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final o.a invoke(String str) {
            if (Intrinsics.a(str, "#C-0002-0401")) {
                return o.a.EC_TOKEN_EXPIRED;
            }
            return null;
        }
    }

    /* compiled from: Failure.kt */
    /* loaded from: classes2.dex */
    public static final class g extends ms.j implements Function1<String, o.a> {

        /* renamed from: a, reason: collision with root package name */
        public static final g f14864a = new g();

        public g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final o.a invoke(String str) {
            String str2 = str;
            if (Intrinsics.a(str2, "#C-0002-0404")) {
                return o.a.SCAN;
            }
            if (Intrinsics.a(str2, "#C-0000-0404")) {
                return o.a.EC_TOKEN_EXPIRED;
            }
            return null;
        }
    }

    /* compiled from: Failure.kt */
    /* loaded from: classes2.dex */
    public static final class h extends ms.j implements Function1<String, o.a> {

        /* renamed from: a, reason: collision with root package name */
        public static final h f14865a = new h();

        public h() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final o.a invoke(String str) {
            if (Intrinsics.a(str, "#C-0001-0422")) {
                return o.a.BASKET_EXCEED_LIMIT;
            }
            return null;
        }
    }

    /* compiled from: Failure.kt */
    /* loaded from: classes2.dex */
    public static final class i extends ms.j implements Function1<String, o.a> {

        /* renamed from: a, reason: collision with root package name */
        public static final i f14866a = new i();

        public i() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final o.a invoke(String str) {
            if (Intrinsics.a(str, "#C-0000-0429")) {
                return o.a.ACCESS_RESTRICTION;
            }
            return null;
        }
    }

    /* compiled from: Failure.kt */
    /* loaded from: classes2.dex */
    public static final class j extends ms.j implements Function1<String, o.a> {

        /* renamed from: a, reason: collision with root package name */
        public static final j f14867a = new j();

        public j() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final o.a invoke(String str) {
            if (Intrinsics.a(str, "#C-0000-0433")) {
                return o.a.ALTERATION_DISABLED;
            }
            return null;
        }
    }

    static {
        o.a aVar = o.a.BASKET_EXCEED_LIMIT;
        f14857c = l0.f(new Pair(Integer.valueOf(HttpStatus.HTTP_OK), o.a.EC_TOKEN_EXPIRED), new Pair(429, o.a.ACCESS_RESTRICTION), new Pair(465, aVar), new Pair(665, aVar), new Pair(113, o.a.DUPLICATE_SUBMISSION_ERROR));
    }

    @NotNull
    public static final o.b a(@NotNull Throwable th2) {
        Intrinsics.checkNotNullParameter(th2, "<this>");
        if (th2 instanceof ApiException) {
            return new o.b.C0201b(String.valueOf(((ApiException) th2).f7977a));
        }
        if (th2 instanceof SpaException) {
            return new o.b.d(String.valueOf(((SpaException) th2).f7983b));
        }
        if (th2 instanceof JsonSyntaxException) {
            return new o.b.a("106");
        }
        if (th2 instanceof NetworkNotAvailableException) {
            return new o.b.a("103");
        }
        if (th2 instanceof QueueItException) {
            return new o.b.c(String.valueOf(((QueueItException) th2).f7979a));
        }
        return new o.b.a("109");
    }

    @NotNull
    public static final o.a b(@NotNull Throwable th2, @NotNull o.a defValue) {
        o.a aVar;
        Intrinsics.checkNotNullParameter(th2, "<this>");
        Intrinsics.checkNotNullParameter(defValue, "defValue");
        if (th2 instanceof ApiException) {
            ApiException apiException = (ApiException) th2;
            vt.a.f33658a.a("ApiException code = " + apiException.f7977a + ", id = " + apiException.f7978b, new Object[0]);
            Function1<String, o.a> function1 = f14856b.get(Integer.valueOf(apiException.f7977a));
            if (function1 == null || (aVar = function1.invoke(apiException.f7978b)) == null) {
                return defValue;
            }
        } else if (th2 instanceof SpaException) {
            SpaException spaException = (SpaException) th2;
            vt.a.f33658a.a("SpaException statusCode = " + spaException.f7982a + " code = " + spaException.f7983b + " ", new Object[0]);
            aVar = f14857c.get(spaException.f7983b);
            if (aVar == null) {
                return defValue;
            }
        } else {
            if (th2 instanceof NetworkNotAvailableException) {
                return o.a.OFFLINE;
            }
            if (th2 instanceof QueueItException) {
                return o.a.MUST_BE_QUEUED;
            }
            return defValue;
        }
        return aVar;
    }

    @NotNull
    public static final o.a d(@NotNull Throwable th2, @NotNull o.a defValue) {
        o.a aVar;
        Intrinsics.checkNotNullParameter(th2, "<this>");
        Intrinsics.checkNotNullParameter(defValue, "defValue");
        if (th2 instanceof ApiException) {
            ApiException apiException = (ApiException) th2;
            vt.a.f33658a.a("ApiException code = " + apiException.f7977a + ", id = " + apiException.f7978b, new Object[0]);
            Function1<String, o.a> function1 = f14855a.get(Integer.valueOf(apiException.f7977a));
            if (function1 == null || (aVar = function1.invoke(apiException.f7978b)) == null) {
                return defValue;
            }
        } else if (th2 instanceof SpaException) {
            SpaException spaException = (SpaException) th2;
            vt.a.f33658a.a("SpaException statusCode = " + spaException.f7982a + " code = " + spaException.f7983b + " ", new Object[0]);
            aVar = f14857c.get(spaException.f7983b);
            if (aVar == null) {
                return defValue;
            }
        } else {
            if (th2 instanceof NetworkNotAvailableException) {
                return o.a.OFFLINE;
            }
            return defValue;
        }
        return aVar;
    }
}
