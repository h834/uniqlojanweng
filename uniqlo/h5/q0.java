package h5;

import android.util.Log;
import androidx.work.d;
import g5.l;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* compiled from: WorkerWrapper.java */
/* loaded from: classes.dex */
public final class q0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f15515a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r0 f15516b;

    public q0(r0 r0Var, String str) {
        this.f15516b = r0Var;
        this.f15515a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f15515a;
        r0 r0Var = this.f15516b;
        try {
            try {
                d.a aVar = r0Var.f15543x.get();
                if (aVar == null) {
                    g5.l.d().b(r0.f15528z, r0Var.f15531c.f27071c + " returned a null result. Treating it as a failure.");
                } else {
                    g5.l.d().a(r0.f15528z, r0Var.f15531c.f27071c + " returned a " + aVar + ".");
                    r0Var.f15534f = aVar;
                }
            } catch (InterruptedException e10) {
                e = e10;
                g5.l.d().c(r0.f15528z, str + " failed because it threw an exception/error", e);
            } catch (CancellationException e11) {
                g5.l d5 = g5.l.d();
                String str2 = r0.f15528z;
                String str3 = str + " was cancelled";
                if (((l.a) d5).f14615c <= 4) {
                    Log.i(str2, str3, e11);
                }
            } catch (ExecutionException e12) {
                e = e12;
                g5.l.d().c(r0.f15528z, str + " failed because it threw an exception/error", e);
            }
        } finally {
            r0Var.b();
        }
    }
}
