package q5;

import androidx.work.WorkerParameters;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StartWorkRunnable.kt */
/* loaded from: classes.dex */
public final class r implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final h5.r f28132a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final h5.w f28133b;

    /* renamed from: c, reason: collision with root package name */
    public final WorkerParameters.a f28134c;

    public r(@NotNull h5.r processor, @NotNull h5.w startStopToken, WorkerParameters.a aVar) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        Intrinsics.checkNotNullParameter(startStopToken, "startStopToken");
        this.f28132a = processor;
        this.f28133b = startStopToken;
        this.f28134c = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f28132a.f(this.f28133b, this.f28134c);
    }
}
