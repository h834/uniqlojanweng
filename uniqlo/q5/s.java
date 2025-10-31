package q5;

import h5.r0;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StopWorkRunnable.kt */
/* loaded from: classes.dex */
public final class s implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final h5.r f28135a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final h5.w f28136b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f28137c;

    /* renamed from: d, reason: collision with root package name */
    public final int f28138d;

    public s(@NotNull h5.r processor, @NotNull h5.w token, boolean z10, int i10) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        Intrinsics.checkNotNullParameter(token, "token");
        this.f28135a = processor;
        this.f28136b = token;
        this.f28137c = z10;
        this.f28138d = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean d5;
        r0 b9;
        if (this.f28137c) {
            h5.r rVar = this.f28135a;
            h5.w wVar = this.f28136b;
            int i10 = this.f28138d;
            rVar.getClass();
            String str = wVar.f15558a.f27060a;
            synchronized (rVar.f15527k) {
                b9 = rVar.b(str);
            }
            d5 = h5.r.d(str, b9, i10);
        } else {
            h5.r rVar2 = this.f28135a;
            h5.w wVar2 = this.f28136b;
            int i11 = this.f28138d;
            rVar2.getClass();
            String str2 = wVar2.f15558a.f27060a;
            synchronized (rVar2.f15527k) {
                if (rVar2.f15523f.get(str2) != null) {
                    g5.l.d().a(h5.r.f15517l, "Ignored stopWork. WorkerWrapper " + str2 + " is in foreground");
                } else {
                    Set set = (Set) rVar2.h.get(str2);
                    if (set != null && set.contains(wVar2)) {
                        d5 = h5.r.d(str2, rVar2.b(str2), i11);
                    }
                }
                d5 = false;
            }
        }
        g5.l.d().a(g5.l.f("StopWorkRunnable"), "StopWorkRunnable for " + this.f28136b.f15558a.f27060a + "; Processor.stopWork = " + d5);
    }
}
