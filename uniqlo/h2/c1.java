package h2;

import android.os.Looper;
import java.util.concurrent.TimeoutException;

/* compiled from: PlayerMessage.java */
/* loaded from: classes.dex */
public final class c1 {

    /* renamed from: a, reason: collision with root package name */
    public final b f15166a;

    /* renamed from: b, reason: collision with root package name */
    public final a f15167b;

    /* renamed from: c, reason: collision with root package name */
    public final d2.b f15168c;

    /* renamed from: d, reason: collision with root package name */
    public int f15169d;

    /* renamed from: e, reason: collision with root package name */
    public Object f15170e;

    /* renamed from: f, reason: collision with root package name */
    public final Looper f15171f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f15172g;
    public boolean h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f15173i;

    /* compiled from: PlayerMessage.java */
    /* loaded from: classes.dex */
    public interface a {
    }

    /* compiled from: PlayerMessage.java */
    /* loaded from: classes.dex */
    public interface b {
        void r(int i10, Object obj);
    }

    public c1(i0 i0Var, b bVar, androidx.media3.common.t tVar, int i10, d2.b bVar2, Looper looper) {
        this.f15167b = i0Var;
        this.f15166a = bVar;
        this.f15171f = looper;
        this.f15168c = bVar2;
    }

    public final synchronized void a(long j10) {
        boolean z10;
        boolean z11;
        ac.g.i(this.f15172g);
        if (this.f15171f.getThread() != Thread.currentThread()) {
            z10 = true;
        } else {
            z10 = false;
        }
        ac.g.i(z10);
        long d5 = this.f15168c.d() + j10;
        while (true) {
            z11 = this.f15173i;
            if (z11 || j10 <= 0) {
                break;
            }
            this.f15168c.c();
            wait(j10);
            j10 = d5 - this.f15168c.d();
        }
        if (!z11) {
            throw new TimeoutException("Message delivery timed out.");
        }
    }

    public final synchronized void b(boolean z10) {
        this.h = z10 | this.h;
        this.f15173i = true;
        notifyAll();
    }

    public final void c() {
        ac.g.i(!this.f15172g);
        this.f15172g = true;
        i0 i0Var = (i0) this.f15167b;
        synchronized (i0Var) {
            if (!i0Var.H && i0Var.f15298r.getThread().isAlive()) {
                i0Var.f15296p.j(14, this).a();
                return;
            }
            d2.k.f("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            b(false);
        }
    }
}
