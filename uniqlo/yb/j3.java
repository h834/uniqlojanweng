package yb;

import android.os.Bundle;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final /* synthetic */ class j3 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37046a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f37047b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i3 f37048c;

    public /* synthetic */ j3(i3 i3Var, AtomicReference atomicReference, int i10) {
        this.f37046a = i10;
        this.f37048c = i3Var;
        this.f37047b = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f37046a) {
            case 0:
                AtomicReference atomicReference = this.f37047b;
                i3 i3Var = this.f37048c;
                Bundle a10 = i3Var.g().f36999x.a();
                m4 n10 = i3Var.n();
                n10.i();
                n10.p();
                n10.s(new q4(n10, atomicReference, n10.F(false), a10, 0));
                return;
            default:
                synchronized (this.f37047b) {
                    try {
                        AtomicReference atomicReference2 = this.f37047b;
                        e e10 = this.f37048c.e();
                        String s10 = this.f37048c.j().s();
                        e10.getClass();
                        atomicReference2.set(Boolean.valueOf(e10.v(s10, b0.M)));
                    } finally {
                        this.f37047b.notify();
                    }
                }
                return;
        }
    }
}
