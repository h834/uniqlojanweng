package of;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Set;
import java.util.concurrent.Executor;
import l7.l;
import of.e;
import r0.m;

/* compiled from: DefaultHeartBeatController.java */
/* loaded from: classes2.dex */
public final class b implements d, e {

    /* renamed from: a, reason: collision with root package name */
    public final fg.b<f> f25819a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f25820b;

    /* renamed from: c, reason: collision with root package name */
    public final fg.b<zg.g> f25821c;

    /* renamed from: d, reason: collision with root package name */
    public final Set<c> f25822d;

    /* renamed from: e, reason: collision with root package name */
    public final Executor f25823e;

    public b() {
        throw null;
    }

    public b(Context context, String str, Set<c> set, fg.b<zg.g> bVar, Executor executor) {
        this.f25819a = new fe.d(context, str);
        this.f25822d = set;
        this.f25823e = executor;
        this.f25821c = bVar;
        this.f25820b = context;
    }

    @Override // of.d
    public final Task<String> a() {
        if (!m.a(this.f25820b)) {
            return Tasks.forResult("");
        }
        return Tasks.call(this.f25823e, new l(this, 3));
    }

    @Override // of.e
    @NonNull
    public final synchronized e.a b() {
        boolean g4;
        long currentTimeMillis = System.currentTimeMillis();
        f fVar = this.f25819a.get();
        synchronized (fVar) {
            g4 = fVar.g(currentTimeMillis);
        }
        if (g4) {
            synchronized (fVar) {
                String d5 = fVar.d(System.currentTimeMillis());
                fVar.f25824a.edit().putString("last-used-date", d5).commit();
                fVar.f(d5);
            }
            return e.a.GLOBAL;
        }
        return e.a.NONE;
    }

    public final void c() {
        if (this.f25822d.size() <= 0) {
            Tasks.forResult(null);
        } else if (!m.a(this.f25820b)) {
            Tasks.forResult(null);
        } else {
            Tasks.call(this.f25823e, new q5.g(this, 6));
        }
    }
}
