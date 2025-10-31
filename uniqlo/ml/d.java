package ml;

import ac.g;
import an.o1;
import an.s1;
import com.uniqlo.sg.catalogue.R;
import gk.t;
import h1.n;
import hr.h0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lj.l0;
import ms.j;
import org.jetbrains.annotations.NotNull;
import q8.a1;
import wq.o;

/* compiled from: NativeLoginViewModel.kt */
/* loaded from: classes2.dex */
public final class d extends rj.a {

    @NotNull
    public final tr.b<o1> A;

    @NotNull
    public final tr.b<Unit> B;

    @NotNull
    public final tr.b<o1> C;

    @NotNull
    public final tr.b<o1> D;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final b f23311p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final t f23312q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final o f23313r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public String f23314s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public String f23315t;

    @NotNull
    public final n u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final n f23316v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final n f23317w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final n f23318x;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f23319y;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f23320z;

    /* compiled from: NativeLoginViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class a extends j implements Function1<gk.n, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public static final a f23321a = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(gk.n nVar) {
            gk.n it = nVar;
            Intrinsics.checkNotNullParameter(it, "it");
            return Unit.f21786a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(@NotNull b useCase, @NotNull hj.a analyticsManager, @NotNull t resourceProvider, @NotNull o observeOnScheduler) {
        super(useCase);
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        Intrinsics.checkNotNullParameter(analyticsManager, "analyticsManager");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        this.f23311p = useCase;
        this.f23312q = resourceProvider;
        this.f23313r = observeOnScheduler;
        this.f23314s = "";
        this.f23315t = "";
        this.u = new n(true);
        this.f23316v = new n(false);
        this.f23317w = new n(false);
        this.f23318x = new n(false);
        this.f23319y = androidx.activity.b.l("create(...)");
        this.f23320z = androidx.activity.b.l("create(...)");
        this.A = androidx.activity.b.l("create(...)");
        this.B = androidx.activity.b.l("create(...)");
        this.C = androidx.activity.b.l("create(...)");
        this.D = androidx.activity.b.l("create(...)");
    }

    public final void A() {
        a1 a1Var = g.f451b;
        if (a1Var != null) {
            if (l0.a(a1Var) == s1.CA) {
                this.f23317w.s(true);
            }
            h0 r10 = s().r(this.f23313r);
            Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
            or.a.a(or.c.h(r10, null, null, a.f23321a, 3), this.f29715i);
            return;
        }
        Intrinsics.k("regionPreferences");
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001c, code lost:
    
        if (r1 != false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x() {
        boolean z10;
        boolean z11;
        n nVar = this.f23318x;
        boolean z12 = true;
        if (this.f23314s.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (this.f23315t.length() > 0) {
                z11 = true;
            } else {
                z11 = false;
            }
        }
        z12 = false;
        nVar.s(z12);
    }

    public final String y(int i10) {
        return this.f23312q.getString(i10);
    }

    @NotNull
    public final String z() {
        String str = y(R.string.text_termsof_conditions) + " / " + y(R.string.text_privacy_policy);
        Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        return str;
    }
}
