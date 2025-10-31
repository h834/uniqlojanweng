package ka;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import ea.s;
import h2.c0;
import java.util.Objects;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f20756a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f20757b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f20758c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f20759d;

    public /* synthetic */ e(h hVar, ea.j jVar, int i10, Runnable runnable) {
        this.f20756a = hVar;
        this.f20757b = jVar;
        this.f20758c = i10;
        this.f20759d = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z10;
        s sVar = this.f20757b;
        int i10 = this.f20758c;
        Runnable runnable = this.f20759d;
        h hVar = this.f20756a;
        ma.a aVar = hVar.f20772f;
        try {
            try {
                la.d dVar = hVar.f20769c;
                Objects.requireNonNull(dVar);
                aVar.M(new a1.d(dVar, 8));
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) hVar.f20767a.getSystemService("connectivity")).getActiveNetworkInfo();
                if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    aVar.M(new c0(hVar, sVar, i10));
                } else {
                    hVar.a(sVar, i10);
                }
            } catch (SynchronizationException unused) {
                hVar.f20770d.b(sVar, i10 + 1);
            }
        } finally {
            runnable.run();
        }
    }
}
