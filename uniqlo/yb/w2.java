package yb;

import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-measurement@@22.1.2 */
/* loaded from: classes.dex */
public final class w2 implements Callable<List<b6>> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f37414a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h2 f37415b;

    public w2(h2 h2Var, String str) {
        this.f37414a = str;
        this.f37415b = h2Var;
    }

    @Override // java.util.concurrent.Callable
    public final List<b6> call() {
        h2 h2Var = this.f37415b;
        h2Var.f36980a.X();
        j jVar = h2Var.f36980a.f37279c;
        s5.t(jVar);
        return jVar.q0(this.f37414a);
    }
}
