package h5;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;

/* compiled from: DefaultRunnableScheduler.java */
/* loaded from: classes.dex */
public final class c implements g5.r {

    /* renamed from: a, reason: collision with root package name */
    public final Handler f15474a = Handler.createAsync(Looper.getMainLooper());

    @Override // g5.r
    public final void a(@NonNull Runnable runnable, long j10) {
        this.f15474a.postDelayed(runnable, j10);
    }

    @Override // g5.r
    public final void b(@NonNull Runnable runnable) {
        this.f15474a.removeCallbacks(runnable);
    }
}
