package o;

import java.util.concurrent.Executor;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class b implements Executor {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25522a;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f25522a) {
            case 0:
                c.a().f25525a.f25527b.execute(runnable);
                return;
            case 1:
            default:
                runnable.run();
                return;
            case 2:
                runnable.run();
                return;
            case 3:
                runnable.run();
                return;
            case 4:
                runnable.run();
                return;
            case 5:
                runnable.run();
                return;
        }
    }
}
