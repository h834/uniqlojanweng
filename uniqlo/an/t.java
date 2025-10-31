package an;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DoubleClickPreventer.kt */
/* loaded from: classes2.dex */
public final class t<T> implements yq.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function1<T, Boolean> f1611a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f1612b;

    /* JADX WARN: Multi-variable type inference failed */
    public t(Function1<? super T, Boolean> function1, r rVar) {
        this.f1611a = function1;
        this.f1612b = rVar;
    }

    @Override // yq.k
    public final boolean test(@NotNull T it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!this.f1611a.invoke(it).booleanValue() && !Intrinsics.a(this.f1612b.f1593a.F(), Boolean.TRUE)) {
            return false;
        }
        return true;
    }
}
