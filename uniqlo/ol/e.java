package ol;

import an.o1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ms.c0;
import org.jetbrains.annotations.NotNull;

/* compiled from: NewOnboardingViewModel.kt */
/* loaded from: classes2.dex */
public final class e extends rj.a {

    @NotNull
    public final h1.n A;

    @NotNull
    public final h1.n B;

    @NotNull
    public final h1.n C;

    @NotNull
    public final ArrayList D;
    public List<pl.a> E;

    @NotNull
    public ol.a F;

    @NotNull
    public final ArrayList G;

    @NotNull
    public List<pl.c> H;

    @NotNull
    public final ArrayList I;

    @NotNull
    public List<? extends Pair<String, ? extends List<pl.b>>> J;

    @NotNull
    public final tr.b<o1> K;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final ol.c f26644p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final km.a f26645q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final hj.j f26646r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f26647s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final tr.b<List<ol.a>> f26648t;

    @NotNull
    public final tr.b<o1> u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final tr.b<Integer> f26649v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final tr.b<Integer> f26650w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f26651x;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f26652y;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f26653z;

    /* compiled from: NewOnboardingViewModel.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f26654a;

        static {
            int[] iArr = new int[ol.a.values().length];
            try {
                iArr[ol.a.GENDER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ol.a.CATEGORY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ol.a.FASHION_TASTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ol.a.NOTIFICATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f26654a = iArr;
        }
    }

    /* compiled from: NewOnboardingViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class b<T> implements yq.e {
        public b() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            List it = (List) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            List<pl.a> a10 = c0.a(it);
            e eVar = e.this;
            eVar.getClass();
            Intrinsics.checkNotNullParameter(a10, "<set-?>");
            eVar.E = a10;
            eVar.u.c(o1.f1589a);
        }
    }

    /* compiled from: NewOnboardingViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class c<T> implements yq.e {
        public c() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            List<? extends Pair<String, ? extends List<pl.b>>> it = (List) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            e eVar = e.this;
            eVar.getClass();
            Intrinsics.checkNotNullParameter(it, "<set-?>");
            eVar.J = it;
            eVar.f26653z.c(o1.f1589a);
        }
    }

    /* compiled from: NewOnboardingViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class d extends ms.j implements Function1<Throwable, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public static final d f26657a = new d();

        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Throwable th2) {
            Throwable it = th2;
            Intrinsics.checkNotNullParameter(it, "it");
            return Unit.f21786a;
        }
    }

    /* compiled from: NewOnboardingViewModel.kt */
    /* renamed from: ol.e$e, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0346e extends ms.j implements Function0<Unit> {
        public C0346e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            e.this.f26647s.c(o1.f1589a);
            return Unit.f21786a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(@NotNull ol.c useCase, @NotNull km.a startupConsentUseCase, @NotNull hj.j firebaseAnalyticsManager) {
        super(useCase);
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        Intrinsics.checkNotNullParameter(startupConsentUseCase, "startupConsentUseCase");
        Intrinsics.checkNotNullParameter(firebaseAnalyticsManager, "firebaseAnalyticsManager");
        this.f26644p = useCase;
        this.f26645q = startupConsentUseCase;
        this.f26646r = firebaseAnalyticsManager;
        this.f26647s = androidx.activity.b.l("create(...)");
        this.f26648t = androidx.activity.b.l("create(...)");
        this.u = androidx.activity.b.l("create(...)");
        this.f26649v = androidx.activity.b.l("create(...)");
        this.f26650w = androidx.activity.b.l("create(...)");
        this.f26651x = androidx.activity.b.l("create(...)");
        this.f26652y = androidx.activity.b.l("create(...)");
        this.f26653z = androidx.activity.b.l("create(...)");
        this.A = new h1.n(false);
        this.B = new h1.n(false);
        this.C = new h1.n(false);
        this.D = new ArrayList();
        this.F = ol.a.GENDER;
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new ArrayList();
        this.J = new ArrayList();
        this.K = androidx.activity.b.l("create(...)");
    }

    public final void A(int i10, boolean z10) {
        List list;
        ol.a.Companion.getClass();
        list = ol.a.allNewOnboardings;
        ol.a aVar = (ol.a) list.get(i10);
        this.F = aVar;
        int i11 = a.f26654a[aVar.ordinal()];
        h1.n nVar = this.B;
        boolean z11 = true;
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 == 4) {
                        nVar.s(true);
                    }
                } else {
                    nVar.s(!this.I.isEmpty());
                }
            } else {
                nVar.s(!this.D.isEmpty());
            }
        } else {
            nVar.s(!this.G.isEmpty());
        }
        h1.n nVar2 = this.A;
        if (this.F != ol.a.NOTIFICATION) {
            z11 = false;
        }
        nVar2.s(z11);
        if (z10) {
            if (nVar2.f15069b) {
                this.f26646r.s("uniqlo_app");
            }
            hj.j.t(this.f26646r, "on_boarding", "display_on_boarding", this.F.getGaLabel(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
        }
    }

    public final void B(String str, String str2) {
        hj.j.t(this.f26646r, "on_boarding", str, str2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
    }

    public final void x() {
        xq.b v4 = this.f26644p.g3(this.G).r(vq.b.a()).v(new b(), ar.a.f6230e, ar.a.f6228c);
        Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
        or.a.a(v4, this.f29715i);
    }

    public final void y() {
        xq.b v4 = this.f26644p.d3(this.G).r(vq.b.a()).v(new c(), ar.a.f6230e, ar.a.f6228c);
        Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
        or.a.a(v4, this.f29715i);
    }

    public final void z() {
        or.a.a(or.c.f(this.f26645q.d2(), d.f26657a, new C0346e()), this.f29715i);
    }
}
