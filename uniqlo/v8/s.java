package v8;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: SearchDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class s<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l<Object, Object, Object, Object> f33184a;

    public s(l<Object, Object, Object, Object> lVar) {
        this.f33184a = lVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f33184a.f33141s.c(it);
    }
}
