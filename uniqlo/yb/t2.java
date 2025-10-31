package yb;

import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-measurement@@22.1.2 */
/* loaded from: classes.dex */
public final class t2 implements Callable<byte[]> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h2 f37307a;

    public t2(h2 h2Var, z zVar, String str) {
        this.f37307a = h2Var;
    }

    @Override // java.util.concurrent.Callable
    public final byte[] call() {
        h2 h2Var = this.f37307a;
        h2Var.f36980a.X();
        i4 i4Var = h2Var.f36980a.f37284p;
        s5.t(i4Var);
        i4Var.i();
        ((d2) i4Var.f15764b).getClass();
        throw new IllegalStateException("Unexpected call on client side");
    }
}
