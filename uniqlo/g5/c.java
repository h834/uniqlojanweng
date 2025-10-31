package g5;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Configuration.kt */
/* loaded from: classes.dex */
public final class c implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final AtomicInteger f14594a = new AtomicInteger(0);

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f14595b;

    public c(boolean z10) {
        this.f14595b = z10;
    }

    @Override // java.util.concurrent.ThreadFactory
    @NotNull
    public final Thread newThread(@NotNull Runnable runnable) {
        String str;
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (this.f14595b) {
            str = "WM.task-";
        } else {
            str = "androidx.work-";
        }
        StringBuilder o10 = a0.a.o(str);
        o10.append(this.f14594a.incrementAndGet());
        return new Thread(runnable, o10.toString());
    }
}
