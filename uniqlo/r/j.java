package r;

import android.util.Log;
import com.uniqlo.sg.catalogue.R;
import java.util.concurrent.Executor;
import r.w;

/* compiled from: BiometricFragment.java */
/* loaded from: classes.dex */
public final class j implements androidx.lifecycle.y<Boolean> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f28912a;

    public j(e eVar) {
        this.f28912a = eVar;
    }

    @Override // androidx.lifecycle.y
    public final void b(Boolean bool) {
        if (bool.booleanValue()) {
            e eVar = this.f28912a;
            if (eVar.w0()) {
                eVar.B0(eVar.y(R.string.fingerprint_not_recognized));
            }
            w wVar = eVar.g0;
            if (!wVar.f28945v) {
                Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
            } else {
                Executor executor = wVar.f28936d;
                if (executor == null) {
                    executor = new w.b();
                }
                executor.execute(new f(eVar));
            }
            w wVar2 = eVar.g0;
            if (wVar2.C == null) {
                wVar2.C = new androidx.lifecycle.x<>();
            }
            w.y(wVar2.C, Boolean.FALSE);
        }
    }
}
