package sd;

import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: com.google.android.play:review@@2.0.1 */
/* loaded from: classes2.dex */
public final class f extends td.h {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f30708b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f30709c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.f30709c = hVar;
        this.f30708b = taskCompletionSource2;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [td.e, android.os.IInterface] */
    @Override // td.h
    public final void a() {
        TaskCompletionSource taskCompletionSource = this.f30708b;
        h hVar = this.f30709c;
        try {
            hVar.f30714a.f31679m.J(hVar.f30715b, i.a(), new g(hVar, taskCompletionSource));
        } catch (RemoteException e10) {
            td.g gVar = h.f30713c;
            Object[] objArr = {hVar.f30715b};
            gVar.getClass();
            if (Log.isLoggable("PlayCore", 6)) {
                Log.e("PlayCore", td.g.b(gVar.f31653a, "error requesting in-app review for %s", objArr), e10);
            }
            taskCompletionSource.trySetException(new RuntimeException(e10));
        }
    }
}
