package p9;

import com.uniqlo.sg.catalogue.R;
import g9.h;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CardListViewModel.kt */
/* loaded from: classes.dex */
public final class t extends g9.b {

    @NotNull
    public final tr.b<n9.a> A;

    @NotNull
    public final tr.b<n9.a> B;

    @NotNull
    public final tr.b<n9.a> C;

    @NotNull
    public final tr.b<n9.a> D;

    @NotNull
    public final tr.b<Boolean> E;

    @NotNull
    public final tr.b<Boolean> F;

    @NotNull
    public final h1.q G;

    @NotNull
    public final h1.q H;

    @NotNull
    public final h1.n I;

    @NotNull
    public final h1.n J;

    @NotNull
    public final h1.n K;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final h9.q f27324p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final g9.h f27325q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final h1.n f27326r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final h1.n f27327s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final h1.n f27328t;

    @NotNull
    public final tr.b<y9.g> u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final tr.b<y9.g> f27329v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final tr.b<y9.g> f27330w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final tr.b<y9.g> f27331x;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final tr.b<y9.g> f27332y;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    public final tr.b<y9.g> f27333z;

    /* compiled from: CardListViewModel.kt */
    /* loaded from: classes.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f27334a;

        static {
            int[] iArr = new int[e1.values().length];
            try {
                iArr[e1.BANK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[e1.CREDITCARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[e1.DPAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f27334a = iArr;
        }
    }

    /* compiled from: CardListViewModel.kt */
    /* loaded from: classes.dex */
    public static final class b<T, R> implements yq.j {
        public b() {
        }

        @Override // yq.j
        public final Object apply(Object obj) {
            String it = (String) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            return h9.q.g(t.this.f27324p, false, 3);
        }
    }

    /* compiled from: CardListViewModel.kt */
    /* loaded from: classes.dex */
    public static final class c<T> implements yq.e {
        public c() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            vt.a.f33658a.a(androidx.activity.b.e("CardList fetchCards error = ", it), new Object[0]);
            Exception exception = (Exception) it;
            t tVar = t.this;
            tVar.getClass();
            Integer w10 = g9.b.w(exception);
            Intrinsics.checkNotNullParameter(exception, "exception");
            tVar.s(new y9.b(true, w10, Integer.valueOf(R.string.text_try_again), new v(tVar)));
        }
    }

    /* compiled from: CardListViewModel.kt */
    /* loaded from: classes.dex */
    public static final class d<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public static final d<T> f27337a = new d<>();

        @Override // yq.e
        public final void accept(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            vt.a.f33658a.b("Error : put designated card id ", new Object[0]);
        }
    }

    /* compiled from: CardListViewModel.kt */
    /* loaded from: classes.dex */
    public static final class e extends ms.j implements Function0<Unit> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ t f27338a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ n9.a f27339b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(n9.a aVar, t tVar) {
            super(0);
            this.f27338a = tVar;
            this.f27339b = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            t tVar = this.f27338a;
            tVar.x(false);
            tVar.D.c(this.f27339b);
            return Unit.f21786a;
        }
    }

    public t(@NotNull h9.q manager, @NotNull g9.h paymentHelper) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(paymentHelper, "paymentHelper");
        this.f27324p = manager;
        this.f27325q = paymentHelper;
        this.f27326r = new h1.n(false);
        this.f27327s = new h1.n(false);
        this.f27328t = new h1.n(false);
        this.u = androidx.activity.b.l("create(...)");
        this.f27329v = androidx.activity.b.l("create(...)");
        this.f27330w = androidx.activity.b.l("create(...)");
        this.f27331x = androidx.activity.b.l("create(...)");
        this.f27332y = androidx.activity.b.l("create(...)");
        this.f27333z = androidx.activity.b.l("create(...)");
        this.A = androidx.activity.b.l("create(...)");
        this.B = androidx.activity.b.l("create(...)");
        this.C = androidx.activity.b.l("create(...)");
        this.D = androidx.activity.b.l("create(...)");
        this.E = androidx.activity.b.l("create(...)");
        this.F = androidx.activity.b.l("create(...)");
        this.G = new h1.q(0);
        this.H = new h1.q(0);
        this.I = new h1.n(false);
        this.J = new h1.n(true);
        this.K = new h1.n(true);
    }

    public final void A(@NotNull n9.a account) {
        Intrinsics.checkNotNullParameter(account, "account");
        if (aj.t.U()) {
            return;
        }
        this.B.c(account);
    }

    public final void B(@NotNull n9.a account) {
        Intrinsics.checkNotNullParameter(account, "account");
        if (aj.t.U()) {
            return;
        }
        this.u.c(y9.g.f36739a);
        this.A.c(account);
    }

    public final void C(@NotNull String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        vt.a.f33658a.a(a0.a.k("putDefaultCardID : ", id2), new Object[0]);
        xq.b m4 = this.f27324p.w(id2, true).c(new wq.d() { // from class: p9.s
            @Override // wq.d
            public final void b(wq.c it) {
                t this$0 = t.this;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it, "it");
                h9.q.g(this$0.f27324p, false, 3);
            }
        }).m();
        Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
        or.a.a(m4, this.f14664d);
    }

    public final void D(n9.a aVar) {
        vt.a.f33658a.a("putDefaultCardId : " + aVar, new Object[0]);
        String str = aVar.f24303e;
        if (str == null) {
            str = "";
        }
        dr.p l10 = this.f27324p.w(str, true).k(vq.b.a()).o(sr.a.f31337c).g(d.f27337a).l();
        Intrinsics.checkNotNullExpressionValue(l10, "onErrorComplete(...)");
        or.a.a(or.c.j(l10, null, new e(aVar, this), 1), this.f14664d);
    }

    public final void x(boolean z10) {
        if (z10) {
            t();
        }
        dr.e eVar = new dr.e(new ir.i(this.f27324p.j(), new b()).k(vq.b.a()).o(sr.a.f31337c).g(new c()).l(), new c8.q(this, 4));
        Intrinsics.checkNotNullExpressionValue(eVar, "doFinally(...)");
        or.a.a(or.c.j(eVar, null, null, 3), this.f14664d);
    }

    public final void y(@NotNull e1 item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (aj.t.U()) {
            return;
        }
        int i10 = a.f27334a[item.ordinal()];
        tr.b<y9.g> bVar = this.u;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3 && !this.I.f15069b) {
                    y9.g gVar = y9.g.f36739a;
                    bVar.c(gVar);
                    this.f27332y.c(gVar);
                    return;
                }
                return;
            }
            if (this.G.f15072b < 2) {
                y9.g gVar2 = y9.g.f36739a;
                bVar.c(gVar2);
                this.f27331x.c(gVar2);
                return;
            }
            return;
        }
        if (this.H.f15072b < 1) {
            y9.g gVar3 = y9.g.f36739a;
            bVar.c(gVar3);
            this.f27330w.c(gVar3);
        }
    }

    public final void z(boolean z10) {
        n9.j jVar;
        if (!aj.t.U()) {
            h9.q qVar = this.f27324p;
            if (!qVar.q().isBlocked()) {
                g9.h hVar = this.f27325q;
                hVar.c("UqpayResume");
                h.a aVar = hVar.f14694b;
                if (aVar != null) {
                    aVar.a("uniqlo_pay", "uniqlo_pay_suspension", "restart");
                }
                this.u.c(y9.g.f36739a);
                if (z10) {
                    jVar = n9.j.ENABLE;
                } else {
                    jVar = n9.j.DISABLE;
                }
                dr.q y10 = qVar.y(jVar);
                cr.f fVar = new cr.f(new q8.f(1, this, z10));
                y10.b(fVar);
                Intrinsics.checkNotNullExpressionValue(fVar, "subscribe(...)");
                or.a.a(fVar, this.f14664d);
            }
        }
    }
}
