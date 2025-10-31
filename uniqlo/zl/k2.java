package zl;

import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import zl.g2;

/* compiled from: ProductRankingListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class k2<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public static final k2<T, R> f38718a = new k2<>();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yq.j
    public final Object apply(Object obj) {
        int intValue;
        boolean z10;
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<name for destructuring parameter 0>");
        Integer num = (Integer) pair.f21784a;
        List list = (List) pair.f21785b;
        Intrinsics.c(num);
        if (num.intValue() < 0) {
            intValue = ((em.d) zr.z.t(list)).f13284a;
        } else {
            intValue = num.intValue();
        }
        List list2 = list;
        ArrayList arrayList = new ArrayList(zr.q.i(list2));
        int i10 = 0;
        for (T t7 : list2) {
            int i11 = i10 + 1;
            if (i10 >= 0) {
                em.d dVar = (em.d) t7;
                int i12 = dVar.f13284a;
                if (i12 == intValue) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                arrayList.add(new g2.a(i12, dVar.f13285b, dVar.f13289f, z10));
                i10 = i11;
            } else {
                zr.p.h();
                throw null;
            }
        }
        return arrayList;
    }
}
