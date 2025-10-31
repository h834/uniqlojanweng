package yb;

import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-measurement@@22.1.2 */
/* loaded from: classes.dex */
public final class p2 implements Callable<List<b6>> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f37194a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f37195b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f37196c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h2 f37197d;

    public p2(h2 h2Var, String str, String str2, String str3) {
        this.f37194a = str;
        this.f37195b = str2;
        this.f37196c = str3;
        this.f37197d = h2Var;
    }

    @Override // java.util.concurrent.Callable
    public final List<b6> call() {
        h2 h2Var = this.f37197d;
        h2Var.f36980a.X();
        j jVar = h2Var.f36980a.f37279c;
        s5.t(jVar);
        return jVar.a0(this.f37194a, this.f37195b, this.f37196c);
    }
}
