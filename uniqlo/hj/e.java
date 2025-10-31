package hj;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import rt.z;

/* compiled from: CertonaDataCollectionManagerImpl.kt */
/* loaded from: classes2.dex */
public final class e implements rt.d<Void> {
    @Override // rt.d
    public final void a(@NotNull rt.b<Void> call, @NotNull z<Void> response) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(response, "response");
        vt.a.f33658a.a("sendData: onResponse", new Object[0]);
    }

    @Override // rt.d
    public final void b(@NotNull rt.b<Void> call, @NotNull Throwable t7) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(t7, "t");
        vt.a.f33658a.g(androidx.activity.b.e("sendData: onFailure: ", t7), new Object[0]);
    }
}
