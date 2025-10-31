package j2;

import android.os.Handler;
import java.util.concurrent.Executor;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class j implements Executor {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Handler f17714a;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f17714a.post(runnable);
    }
}
