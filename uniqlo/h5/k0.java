package h5;

import androidx.work.WorkerParameters;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: WorkLauncher.kt */
/* loaded from: classes.dex */
public final class k0 implements j0 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final r f15486a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final s5.b f15487b;

    public k0(@NotNull r processor, @NotNull s5.b workTaskExecutor) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        Intrinsics.checkNotNullParameter(workTaskExecutor, "workTaskExecutor");
        this.f15486a = processor;
        this.f15487b = workTaskExecutor;
    }

    @Override // h5.j0
    public final void d(@NotNull w workSpecId, int i10) {
        Intrinsics.checkNotNullParameter(workSpecId, "workSpecId");
        this.f15487b.d(new q5.s(this.f15486a, workSpecId, false, i10));
    }

    @Override // h5.j0
    public final void e(@NotNull w workSpecId, WorkerParameters.a aVar) {
        Intrinsics.checkNotNullParameter(workSpecId, "workSpecId");
        this.f15487b.d(new q5.r(this.f15486a, workSpecId, aVar));
    }
}
