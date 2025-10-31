package yb;

import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-measurement@@22.1.2 */
/* loaded from: classes.dex */
public final class r2 implements Callable<List<d>> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f37252a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f37253b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f37254c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h2 f37255d;

    public r2(h2 h2Var, String str, String str2, String str3) {
        this.f37252a = str;
        this.f37253b = str2;
        this.f37254c = str3;
        this.f37255d = h2Var;
    }

    @Override // java.util.concurrent.Callable
    public final List<d> call() {
        h2 h2Var = this.f37255d;
        h2Var.f36980a.X();
        j jVar = h2Var.f36980a.f37279c;
        s5.t(jVar);
        return jVar.z(this.f37252a, this.f37253b, this.f37254c);
    }
}
