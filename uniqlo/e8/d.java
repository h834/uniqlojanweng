package e8;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InventoryDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class d<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b<Object, Object> f12585a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f12586b;

    public d(b<Object, Object> bVar, String str) {
        this.f12585a = bVar;
        this.f12586b = str;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        Pair<String, Object> it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        b<Object, Object> bVar = this.f12585a;
        bVar.f12574f.b(it, this.f12586b);
        bVar.f12575g.c(it);
    }
}
