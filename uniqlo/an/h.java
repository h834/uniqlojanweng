package an;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AutoClearedValue.kt */
/* loaded from: classes2.dex */
public final class h implements androidx.lifecycle.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i<Object> f1505a;

    public h(i<Object> iVar) {
        this.f1505a = iVar;
    }

    @Override // androidx.lifecycle.d
    public final void n(@NotNull androidx.lifecycle.r owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.f1505a.f1510b = null;
    }
}
