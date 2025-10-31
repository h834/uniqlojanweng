package w7;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: Extensions.kt */
/* loaded from: classes.dex */
public final class p<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f34094a;

    public p(a aVar) {
        this.f34094a = aVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        Throwable error = (Throwable) obj;
        Intrinsics.checkNotNullParameter(error, "error");
        return wq.b.i(this.f34094a.a(error));
    }
}
