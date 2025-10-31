package xe;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import xe.q;

/* compiled from: CrashlyticsController.java */
/* loaded from: classes2.dex */
public final class p implements SuccessContinuation<ff.c, Void> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q.a f35607a;

    public p(q.a aVar) {
        this.f35607a = aVar;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    @NonNull
    public final Task<Void> then(ff.c cVar) {
        if (cVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings at app startup. Cannot send cached reports", null);
            return Tasks.forResult(null);
        }
        q.a aVar = this.f35607a;
        q.a(q.this);
        q qVar = q.this;
        qVar.f35620m.f(null, qVar.f35613e.f37513a);
        qVar.f35624q.trySetResult(null);
        return Tasks.forResult(null);
    }
}
