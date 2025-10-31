package e5;

import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.lifecycle.k;
import androidx.lifecycle.p;
import androidx.lifecycle.r;

/* compiled from: FragmentStateAdapter.java */
/* loaded from: classes.dex */
public final class e implements p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Handler f12504a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Runnable f12505b;

    public e(Handler handler, d dVar) {
        this.f12504a = handler;
        this.f12505b = dVar;
    }

    @Override // androidx.lifecycle.p
    public final void f(@NonNull r rVar, @NonNull k.a aVar) {
        if (aVar == k.a.ON_DESTROY) {
            this.f12504a.removeCallbacks(this.f12505b);
            rVar.getLifecycle().c(this);
        }
    }
}
