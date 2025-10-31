package wl;

import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import v8.a;

/* compiled from: ProductUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class u0 extends ms.j implements Function1<xl.f, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0 f34793a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(e0 e0Var) {
        super(1);
        this.f34793a = e0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(xl.f fVar) {
        xl.f it = fVar;
        Intrinsics.checkNotNullParameter(it, "it");
        List<xl.g> collectionProductModels = it.f35866a;
        e0 e0Var = this.f34793a;
        e0Var.getClass();
        Intrinsics.checkNotNullParameter(collectionProductModels, "collectionProductModels");
        if (!collectionProductModels.isEmpty()) {
            Pair pair = new Pair("", "");
            Iterator<T> it2 = collectionProductModels.iterator();
            int i10 = 0;
            while (true) {
                boolean hasNext = it2.hasNext();
                Object obj = pair.f21785b;
                Object obj2 = pair.f21784a;
                if (hasNext) {
                    Object next = it2.next();
                    int i11 = i10 + 1;
                    if (i10 >= 0) {
                        xl.g gVar = (xl.g) next;
                        String str = obj2 + gVar.f35880a;
                        String str2 = obj + gVar.f35881b;
                        if (i10 != zr.p.d(collectionProductModels)) {
                            str = a0.f.h(str, ",");
                            str2 = a0.f.h(str2, ",");
                        }
                        pair = new Pair(str, str2);
                        i10 = i11;
                    } else {
                        zr.p.h();
                        throw null;
                    }
                } else {
                    v8.a<am.f, jm.c, jm.b, qm.f> aVar = e0Var.f34410n;
                    String str3 = e0Var.C;
                    if (str3 != null) {
                        xq.b m4 = a.C0472a.a(aVar, "key_collection_model_product-".concat(str3), 20, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, (String) obj2, (String) obj, e0Var.f34416t.e(), 20971512).o(e0Var.f14800a).l().m();
                        Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
                        or.a.a(m4, e0Var.f14805f);
                    } else {
                        Intrinsics.k("productId");
                        throw null;
                    }
                }
            }
        }
        return Unit.f21786a;
    }
}
