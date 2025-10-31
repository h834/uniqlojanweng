package gk;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: BaseUseCase.kt */
/* loaded from: classes2.dex */
public final class g<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function0<Unit> f14821a;

    public g(Function0<Unit> function0) {
        this.f14821a = function0;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        ((Boolean) obj).booleanValue();
        Function0<Unit> function0 = this.f14821a;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
