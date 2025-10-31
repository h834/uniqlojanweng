package lj;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ObservableExt.kt */
/* loaded from: classes2.dex */
public final class j0<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function1<T, R> f22522a;

    /* JADX WARN: Multi-variable type inference failed */
    public j0(Function1<? super T, ? extends R> function1) {
        this.f22522a = function1;
    }

    @Override // yq.j
    public final Object apply(Object element) {
        hr.e0 e0Var;
        Intrinsics.checkNotNullParameter(element, "element");
        R invoke = this.f22522a.invoke(element);
        if (invoke != null) {
            e0Var = wq.j.p(invoke);
        } else {
            e0Var = null;
        }
        if (e0Var == null) {
            hr.g0 g0Var = hr.g0.f16278a;
            Intrinsics.checkNotNullExpressionValue(g0Var, "never(...)");
            return g0Var;
        }
        return e0Var;
    }
}
