package nd;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;
import od.s;
import od.x;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* loaded from: classes2.dex */
public class j extends od.i {

    /* renamed from: a, reason: collision with root package name */
    public final od.n f24391a;

    /* renamed from: b, reason: collision with root package name */
    public final TaskCompletionSource f24392b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f24393c;

    public j(m mVar, od.n nVar, TaskCompletionSource taskCompletionSource) {
        this.f24393c = mVar;
        this.f24391a = nVar;
        this.f24392b = taskCompletionSource;
    }

    @Override // od.j
    public void F(Bundle bundle) {
        x xVar = this.f24393c.f24397a;
        TaskCompletionSource taskCompletionSource = this.f24392b;
        synchronized (xVar.f25810f) {
            xVar.f25809e.remove(taskCompletionSource);
        }
        xVar.a().post(new s(xVar));
        this.f24391a.c("onCompleteUpdate", new Object[0]);
    }

    @Override // od.j
    public void z(Bundle bundle) {
        x xVar = this.f24393c.f24397a;
        TaskCompletionSource taskCompletionSource = this.f24392b;
        synchronized (xVar.f25810f) {
            xVar.f25809e.remove(taskCompletionSource);
        }
        xVar.a().post(new s(xVar));
        this.f24391a.c("onRequestInfo", new Object[0]);
    }
}
