package xe;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

/* compiled from: CrashlyticsController.java */
/* loaded from: classes2.dex */
public final class m implements SuccessContinuation<ff.c, Void> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f35599a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f35600b;

    public m(n nVar, String str) {
        this.f35600b = nVar;
        this.f35599a = str;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    @NonNull
    public final Task<Void> then(ff.c cVar) {
        String str = null;
        if (cVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings, cannot send reports at crash time.", null);
            return Tasks.forResult(null);
        }
        Task[] taskArr = new Task[2];
        n nVar = this.f35600b;
        taskArr[0] = q.a(nVar.f35606f);
        q qVar = nVar.f35606f;
        i0 i0Var = qVar.f35620m;
        ye.b bVar = qVar.f35613e.f37513a;
        if (nVar.f35605e) {
            str = this.f35599a;
        }
        taskArr[1] = i0Var.f(str, bVar);
        return Tasks.whenAll((Task<?>[]) taskArr);
    }
}
