package w7;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Extensions.kt */
/* loaded from: classes.dex */
public final class i<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function0<wq.b> f34083a;

    /* JADX WARN: Multi-variable type inference failed */
    public i(Function0<? extends wq.b> function0) {
        this.f34083a = function0;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return this.f34083a.invoke();
    }
}
