package zl;

import an.k;
import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.b2;
import vt.a;
import zl.g3;

/* compiled from: ProductPickupTabViewModel.kt */
/* loaded from: classes2.dex */
public final class f2 extends rj.a implements l3 {

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final a2 f38596p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final tr.a<g3> f38597q;

    /* compiled from: ProductPickupTabViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class a<T, R> implements yq.j {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1<List<em.d>, wq.j<Integer>> f38598a;

        public a(e eVar) {
            this.f38598a = eVar;
        }

        @Override // yq.j
        public final Object apply(Object obj) {
            List<em.d> genders = (List) obj;
            Intrinsics.checkNotNullParameter(genders, "genders");
            wq.j<Integer> invoke = this.f38598a.invoke(genders);
            e2 e2Var = new e2(genders);
            invoke.getClass();
            return new hr.f0(invoke, e2Var);
        }
    }

    /* compiled from: ProductPickupTabViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class b<T, R> implements yq.j {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ z1 f38599a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ y8.c f38600b;

        public b(z1 z1Var, y8.c cVar) {
            this.f38599a = z1Var;
            this.f38600b = cVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:14:0x008d  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0099  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x008f  */
        @Override // yq.j
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object apply(Object obj) {
            z1 z1Var;
            Integer valueOf;
            boolean z10;
            sk.b2 a10;
            Pair pair = (Pair) obj;
            Intrinsics.checkNotNullParameter(pair, "<name for destructuring parameter 0>");
            List list = (List) pair.f21784a;
            int intValue = ((Number) pair.f21785b).intValue();
            List list2 = list;
            ArrayList arrayList = new ArrayList(zr.q.i(list2));
            Iterator<T> it = list2.iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                z1Var = this.f38599a;
                if (!hasNext) {
                    break;
                }
                em.d dVar = (em.d) it.next();
                int i10 = dVar.f13284a;
                arrayList.add(new g3.a(i10, dVar.f13285b, Integer.valueOf(i10), null, null, z1Var.f39045a, "ProductPickUp", null, null, null, null, null, null, null, null, 32664));
            }
            Integer num = null;
            if (intValue == -1) {
                em.d dVar2 = (em.d) zr.z.v(list);
                if (dVar2 != null) {
                    intValue = dVar2.f13284a;
                } else {
                    valueOf = null;
                    String str = z1Var.f39047c;
                    b2.a aVar = sk.b2.Companion;
                    k.a.Companion.getClass();
                    String a11 = k.a.C0021a.a(z1Var.f39045a);
                    if (this.f38600b != y8.c.PERSONALIZED_STORE) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    aVar.getClass();
                    a10 = b2.a.a(a11, z10);
                    if (a10 != null) {
                        num = Integer.valueOf(a10.getTextRes());
                    }
                    return new g3(str, num, arrayList, valueOf);
                }
            }
            valueOf = Integer.valueOf(intValue);
            String str2 = z1Var.f39047c;
            b2.a aVar2 = sk.b2.Companion;
            k.a.Companion.getClass();
            String a112 = k.a.C0021a.a(z1Var.f39045a);
            if (this.f38600b != y8.c.PERSONALIZED_STORE) {
            }
            aVar2.getClass();
            a10 = b2.a.a(a112, z10);
            if (a10 != null) {
            }
            return new g3(str2, num, arrayList, valueOf);
        }
    }

    /* compiled from: ProductPickupTabViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function1<Throwable, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public static final c f38601a = new c();

        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Throwable th2) {
            Throwable it = th2;
            Intrinsics.checkNotNullParameter(it, "it");
            a.C0488a c0488a = vt.a.f33658a;
            it.printStackTrace();
            Unit unit = Unit.f21786a;
            c0488a.a("getGenderCategories: " + unit, new Object[0]);
            return unit;
        }
    }

    /* compiled from: ProductPickupTabViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class d extends ms.j implements Function1<g3, Unit> {
        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(g3 g3Var) {
            g3 it = g3Var;
            Intrinsics.checkNotNullParameter(it, "it");
            f2.this.f38597q.c(it);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductPickupTabViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class e extends ms.j implements Function1<List<? extends em.d>, wq.j<Integer>> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ z1 f38603a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ f2 f38604b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(z1 z1Var, f2 f2Var) {
            super(1);
            this.f38603a = z1Var;
            this.f38604b = f2Var;
        }

        @Override // kotlin.jvm.functions.Function1
        public final wq.j<Integer> invoke(List<? extends em.d> list) {
            Integer num;
            Object obj;
            List<? extends em.d> genders = list;
            Intrinsics.checkNotNullParameter(genders, "genders");
            String str = this.f38603a.f39046b;
            if (str != null) {
                Iterator<T> it = genders.iterator();
                while (true) {
                    num = null;
                    if (it.hasNext()) {
                        obj = it.next();
                        if (kotlin.text.n.j(((em.d) obj).f13289f, str, true)) {
                            break;
                        }
                    } else {
                        obj = null;
                        break;
                    }
                }
                em.d dVar = (em.d) obj;
                if (dVar != null) {
                    num = Integer.valueOf(dVar.f13284a);
                }
                if (num != null) {
                    return wq.j.p(Integer.valueOf(num.intValue()));
                }
            }
            return this.f38604b.f38596p.R0(-1).l();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(@NotNull a2 productPickupListUseCase) {
        super(productPickupListUseCase);
        Intrinsics.checkNotNullParameter(productPickupListUseCase, "productPickupListUseCase");
        this.f38596p = productPickupListUseCase;
        tr.a<g3> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f38597q = D;
    }

    @Override // zl.l3
    @NotNull
    public final tr.a<g3> i() {
        return this.f38597q;
    }

    @Override // zl.l3
    public final void j(g3 g3Var, z1 z1Var, x xVar, y8.c cVar, Context context) {
        if (z1Var != null) {
            wq.m m4 = this.f38596p.l0().m(new a(new e(z1Var, this)));
            b bVar = new b(z1Var, cVar);
            m4.getClass();
            hr.f0 f0Var = new hr.f0(m4, bVar);
            Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
            or.a.a(or.c.h(f0Var, c.f38601a, null, new d(), 2), this.f29715i);
            return;
        }
        throw new IllegalArgumentException("In ProductPickUpTabViewModel, pickupList must not be null");
    }
}
