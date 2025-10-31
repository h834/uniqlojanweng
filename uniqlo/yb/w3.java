package yb;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class w3 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37416a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f37417b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i3 f37418c;

    public /* synthetic */ w3(i3 i3Var, AtomicReference atomicReference, int i10) {
        this.f37416a = i10;
        this.f37417b = atomicReference;
        this.f37418c = i3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f37416a) {
            case 0:
                synchronized (this.f37417b) {
                    try {
                        AtomicReference atomicReference = this.f37417b;
                        e e10 = this.f37418c.e();
                        String s10 = this.f37418c.j().s();
                        e10.getClass();
                        atomicReference.set(e10.s(s10, b0.N));
                    } finally {
                    }
                }
                return;
            default:
                synchronized (this.f37417b) {
                    try {
                        this.f37417b.set(Long.valueOf(this.f37418c.e().q(this.f37418c.j().s(), b0.O)));
                    } finally {
                    }
                }
                return;
        }
    }
}
