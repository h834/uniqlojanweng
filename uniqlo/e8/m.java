package e8;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InventoryDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class m<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f<Object, Object> f12616a;

    public m(f<Object, Object> fVar) {
        this.f12616a = fVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        Pair<String, Object> it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f12616a.h.c(it);
    }
}
