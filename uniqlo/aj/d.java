package aj;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AutoDismissRunnable.kt */
/* loaded from: classes2.dex */
public final class d implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final h f1024a;

    public d(@NotNull h balloon) {
        Intrinsics.checkNotNullParameter(balloon, "balloon");
        this.f1024a = balloon;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1024a.j();
    }
}
