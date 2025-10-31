package dt;

import org.jetbrains.annotations.NotNull;
import ws.k0;

/* compiled from: Tasks.kt */
/* loaded from: classes2.dex */
public final class j extends g {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final Runnable f12370c;

    public j(@NotNull Runnable runnable, long j10, @NotNull h hVar) {
        super(j10, hVar);
        this.f12370c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f12370c.run();
        } finally {
            this.f12367b.a();
        }
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Task[");
        Runnable runnable = this.f12370c;
        sb2.append(runnable.getClass().getSimpleName());
        sb2.append('@');
        sb2.append(k0.a(runnable));
        sb2.append(", ");
        sb2.append(this.f12366a);
        sb2.append(", ");
        sb2.append(this.f12367b);
        sb2.append(']');
        return sb2.toString();
    }
}
