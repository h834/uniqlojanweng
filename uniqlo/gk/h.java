package gk;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: BaseUseCase.kt */
/* loaded from: classes2.dex */
public final class h<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function0<Unit> f14822a;

    public h(Function0<Unit> function0) {
        this.f14822a = function0;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        ((Number) obj).longValue();
        Function0<Unit> function0 = this.f14822a;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
