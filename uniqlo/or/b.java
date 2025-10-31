package or;

import hr.z0;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wq.j;

/* compiled from: Observables.kt */
/* loaded from: classes2.dex */
public final class b implements yq.b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f26907a = new b();

    @NotNull
    public static final z0 a(@NotNull j withLatestFrom, @NotNull j other) {
        Intrinsics.checkNotNullParameter(withLatestFrom, "$this$withLatestFrom");
        Intrinsics.checkNotNullParameter(other, "other");
        withLatestFrom.getClass();
        z0 z0Var = new z0(withLatestFrom, other);
        Intrinsics.checkNotNullExpressionValue(z0Var, "withLatestFrom(other, Bi…n { t, u -> Pair(t, u) })");
        return z0Var;
    }

    @Override // yq.b
    public Object apply(Object obj, Object obj2) {
        return new Pair(obj, obj2);
    }
}
