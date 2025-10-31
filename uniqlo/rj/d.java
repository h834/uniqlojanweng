package rj;

import a2.p;
import aj.t;
import an.o1;
import gk.d0;
import h1.o;
import hr.a0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: IqBaseViewModel.kt */
/* loaded from: classes2.dex */
public abstract class d extends rj.a {

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final vk.b f29722p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final o<Boolean> f29723q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final tr.b<Boolean> f29724r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final tr.b<a> f29725s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final tr.a<String> f29726t;

    @NotNull
    public String u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public String f29727v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f29728w;

    /* compiled from: IqBaseViewModel.kt */
    /* loaded from: classes2.dex */
    public static abstract class a {

        /* compiled from: IqBaseViewModel.kt */
        /* renamed from: rj.d$a$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public static final class C0414a extends a {

            /* renamed from: a, reason: collision with root package name */
            @NotNull
            public static final C0414a f29729a = new C0414a();
        }

        /* compiled from: IqBaseViewModel.kt */
        /* loaded from: classes2.dex */
        public static final class b extends a {

            /* renamed from: a, reason: collision with root package name */
            @NotNull
            public static final b f29730a = new b();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(@NotNull d0 useCase, @NotNull vk.b iqUseCase) {
        super(useCase);
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        Intrinsics.checkNotNullParameter(iqUseCase, "iqUseCase");
        this.f29722p = iqUseCase;
        this.f29723q = new o<>(Boolean.FALSE);
        this.f29724r = androidx.activity.b.l("create(...)");
        this.f29725s = androidx.activity.b.l("create(...)");
        tr.a<String> E = tr.a.E("");
        Intrinsics.checkNotNullExpressionValue(E, "createDefault(...)");
        this.f29726t = E;
        this.u = "";
        this.f29727v = "";
        this.f29728w = androidx.activity.b.l("create(...)");
    }

    @NotNull
    public final tr.b<o1> A() {
        return this.f29728w;
    }

    @NotNull
    public final tr.b<Boolean> B() {
        return this.f29724r;
    }

    @NotNull
    public final a0 C() {
        tr.a<String> aVar = this.f29726t;
        return p.g(aVar, aVar, "hide(...)");
    }

    public final void D() {
        if (t.U()) {
            return;
        }
        x();
        this.f29722p.U1();
    }

    public final void E() {
        if (t.U()) {
            return;
        }
        this.f29725s.c(a.C0414a.f29729a);
    }

    public final void F(String str) {
        if (str == null) {
            x();
        } else if (!this.f29722p.a3()) {
            x();
        } else {
            this.f29726t.c(str);
        }
    }

    public final void x() {
        this.f29726t.c("");
    }

    @NotNull
    public final String y() {
        String F = this.f29726t.F();
        if (F != null) {
            return F;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    @NotNull
    public final tr.b<a> z() {
        return this.f29725s;
    }
}
