package yb;

import java.util.concurrent.Executor;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class n3 implements Executor {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i3 f37163a;

    public n3(i3 i3Var) {
        this.f37163a = i3Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f37163a.zzl().r(runnable);
    }
}
