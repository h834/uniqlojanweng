package n8;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: OrderStatusDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class c<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f<Object> f24284a;

    public c(f<Object> fVar) {
        this.f24284a = fVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f24284a.f24294f.c(it);
    }
}
