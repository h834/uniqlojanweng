package zl;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zl.g2;
import zl.g3;

/* compiled from: ProductRankingTabViewModel.kt */
/* loaded from: classes2.dex */
public final class r2 extends rj.a implements l3 {

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final g2 f38912p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final tr.a<g3> f38913q;

    /* compiled from: ProductRankingTabViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class a<T, R> implements yq.j {

        /* renamed from: a, reason: collision with root package name */
        public static final a<T, R> f38914a = new a<>();

        @Override // yq.j
        public final Object apply(Object obj) {
            List genders = (List) obj;
            Intrinsics.checkNotNullParameter(genders, "genders");
            List<g2.a> list = genders;
            ArrayList arrayList = new ArrayList(zr.q.i(list));
            for (g2.a aVar : list) {
                int i10 = aVar.f38629a;
                arrayList.add(new g3.a(i10, aVar.f38630b, Integer.valueOf(i10), null, null, null, null, aVar.f38632d, null, null, null, null, null, null, null, 32632));
            }
            for (g2.a aVar2 : list) {
                if (aVar2.f38631c) {
                    return new g3((String) null, arrayList, Integer.valueOf(aVar2.f38629a), 3);
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
    }

    /* compiled from: ProductRankingTabViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function1<g3, Unit> {
        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(g3 g3Var) {
            g3 it = g3Var;
            Intrinsics.checkNotNullParameter(it, "it");
            r2.this.f38913q.c(it);
            return Unit.f21786a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r2(@NotNull g2 productRankingListUseCase) {
        super(productRankingListUseCase);
        Intrinsics.checkNotNullParameter(productRankingListUseCase, "productRankingListUseCase");
        this.f38912p = productRankingListUseCase;
        tr.a<g3> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f38913q = D;
    }

    @Override // zl.l3
    @NotNull
    public final tr.a<g3> i() {
        return this.f38913q;
    }

    @Override // zl.l3
    public final void j(g3 g3Var, z1 z1Var, x xVar, y8.c cVar, Context context) {
        hr.f0 l02 = this.f38912p.l0();
        yq.j jVar = a.f38914a;
        l02.getClass();
        hr.f0 f0Var = new hr.f0(l02, jVar);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        or.a.a(or.c.h(f0Var, null, null, new b(), 3), this.f29715i);
    }
}
