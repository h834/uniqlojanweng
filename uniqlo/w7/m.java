package w7;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Extensions.kt */
/* loaded from: classes.dex */
public final class m<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function0<wq.p<T>> f34089a;

    /* JADX WARN: Multi-variable type inference failed */
    public m(Function0<? extends wq.p<T>> function0) {
        this.f34089a = function0;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return this.f34089a.invoke();
    }
}
