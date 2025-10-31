package yb;

import com.google.android.gms.internal.measurement.zzm;
import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-measurement@@22.1.2 */
/* loaded from: classes.dex */
public final /* synthetic */ class t1 implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37304a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f37305b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f37306c;

    public /* synthetic */ t1(r1 r1Var, String str) {
        this.f37305b = r1Var;
        this.f37306c = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i10 = this.f37304a;
        Object obj = this.f37306c;
        Object obj2 = this.f37305b;
        switch (i10) {
            case 0:
                return new zzm("internal.remoteConfig", new w1((r1) obj2, (String) obj));
            default:
                h2 h2Var = (h2) obj;
                h2Var.f36980a.X();
                return new h(h2Var.f36980a.b(((u5) obj2).f37339a));
        }
    }

    public t1(h2 h2Var, u5 u5Var) {
        this.f37305b = u5Var;
        this.f37306c = h2Var;
    }
}
