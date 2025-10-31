package sm;

import an.o1;
import h1.o;
import hj.j;
import hr.h0;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreListProductViewModel.kt */
/* loaded from: classes2.dex */
public final class d extends rj.a {

    @NotNull
    public final o<Boolean> A;
    public tm.a B;

    @NotNull
    public final o<tm.b> C;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final sm.b f31158p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final j f31159q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final wq.o f31160r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final wq.o f31161s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f31162t;

    @NotNull
    public final o<String> u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final o<String> f31163v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final o<String> f31164w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final o<String> f31165x;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final o<String> f31166y;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    public final o<Boolean> f31167z;

    /* compiled from: StoreListProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class a extends ms.j implements Function1<Throwable, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public static final a f31168a = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Throwable th2) {
            Throwable it = th2;
            Intrinsics.checkNotNullParameter(it, "it");
            vt.a.f33658a.d(it, a0.a.k("error: ", it.getMessage()), new Object[0]);
            return Unit.f21786a;
        }
    }

    /* compiled from: StoreListProductViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function1<tm.a, Unit> {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f31170b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(1);
            this.f31170b = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(tm.a aVar) {
            String str;
            Object obj;
            tm.a product = aVar;
            Intrinsics.checkNotNullParameter(product, "product");
            d dVar = d.this;
            dVar.getClass();
            Intrinsics.checkNotNullParameter(product, "<set-?>");
            dVar.B = product;
            o<tm.b> oVar = dVar.C;
            tm.b bVar = oVar.f15070b;
            if (bVar == null || (str = bVar.f31782d) == null) {
                str = this.f31170b;
            }
            List<tm.b> list = product.f31776f;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        obj = it.next();
                        if (Intrinsics.a(((tm.b) obj).f31782d, str)) {
                            break;
                        }
                    } else {
                        obj = null;
                        break;
                    }
                }
                tm.b bVar2 = (tm.b) obj;
                if (bVar2 != null) {
                    oVar.s(bVar2);
                }
            }
            return Unit.f21786a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(@NotNull sm.b useCase, @NotNull j firebaseAnalyticsManager, @NotNull wq.o observeOnScheduler, @NotNull wq.o subscribeOnScheduler) {
        super(useCase);
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        Intrinsics.checkNotNullParameter(firebaseAnalyticsManager, "firebaseAnalyticsManager");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        this.f31158p = useCase;
        this.f31159q = firebaseAnalyticsManager;
        this.f31160r = observeOnScheduler;
        this.f31161s = subscribeOnScheduler;
        this.f31162t = androidx.activity.b.l("create(...)");
        this.u = new o<>("");
        this.f31163v = new o<>("");
        this.f31164w = new o<>("");
        this.f31165x = new o<>("");
        this.f31166y = new o<>("");
        Boolean bool = Boolean.TRUE;
        this.f31167z = new o<>(bool);
        this.A = new o<>(bool);
        this.C = new o<>();
    }

    public final void x(String str) {
        h0 r10 = this.f31158p.Q0().x(this.f31161s).r(this.f31160r);
        Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
        or.a.a(or.c.h(r10, a.f31168a, null, new b(str), 2), this.f29715i);
    }
}
