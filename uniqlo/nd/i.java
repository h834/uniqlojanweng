package nd;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* loaded from: classes2.dex */
public final class i extends od.o {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f24388b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f24389c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f24390d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(m mVar, TaskCompletionSource taskCompletionSource, String str, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.f24390d = mVar;
        this.f24388b = str;
        this.f24389c = taskCompletionSource2;
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [android.os.IInterface, od.h] */
    @Override // od.o
    public final void a() {
        TaskCompletionSource taskCompletionSource = this.f24389c;
        m mVar = this.f24390d;
        String str = this.f24388b;
        try {
            mVar.f24397a.f25816m.g(mVar.f24398b, m.a(mVar, str), new l(mVar, taskCompletionSource, str));
        } catch (RemoteException e10) {
            m.f24395e.b(e10, "requestUpdateInfo(%s)", str);
            taskCompletionSource.trySetException(new RuntimeException(e10));
        }
    }
}
