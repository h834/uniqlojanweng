package zl;

import java.util.List;
import kotlin.Pair;

/* compiled from: ProductPickupTabViewModel.kt */
/* loaded from: classes2.dex */
public final class e2<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List<em.d> f38575a;

    public e2(List<em.d> list) {
        this.f38575a = list;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        return new Pair(this.f38575a, Integer.valueOf(((Number) obj).intValue()));
    }
}
