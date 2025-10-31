package an;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DoubleClickPreventer.kt */
/* loaded from: classes2.dex */
public final class u<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f1651a;

    public u(r rVar) {
        this.f1651a = rVar;
    }

    @Override // yq.e
    public final void accept(@NotNull T it) {
        Intrinsics.checkNotNullParameter(it, "it");
        this.f1651a.f1593a.c(Boolean.FALSE);
    }
}
