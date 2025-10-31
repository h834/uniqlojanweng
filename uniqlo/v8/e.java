package v8;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: SearchDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class e<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b<Object, Object, Object, Object> f33117a;

    public e(b<Object, Object, Object, Object> bVar) {
        this.f33117a = bVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f33117a.f33063m.c(it);
    }
}
