package yb;

import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-measurement@@22.1.2 */
/* loaded from: classes.dex */
public final class o2 implements Callable<List<b6>> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f37171a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f37172b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f37173c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h2 f37174d;

    public o2(h2 h2Var, String str, String str2, String str3) {
        this.f37171a = str;
        this.f37172b = str2;
        this.f37173c = str3;
        this.f37174d = h2Var;
    }

    @Override // java.util.concurrent.Callable
    public final List<b6> call() {
        h2 h2Var = this.f37174d;
        h2Var.f36980a.X();
        j jVar = h2Var.f36980a.f37279c;
        s5.t(jVar);
        return jVar.a0(this.f37171a, this.f37172b, this.f37173c);
    }
}
