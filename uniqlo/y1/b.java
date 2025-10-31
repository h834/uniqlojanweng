package y1;

import a0.f;
import android.content.Context;
import androidx.annotation.NonNull;
import mp.t;

/* compiled from: Loader.java */
/* loaded from: classes.dex */
public class b<D> {

    /* renamed from: a, reason: collision with root package name */
    public int f36456a;

    /* renamed from: b, reason: collision with root package name */
    public a<D> f36457b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f36458c = false;

    /* renamed from: d, reason: collision with root package name */
    public boolean f36459d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f36460e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f36461f = false;

    /* compiled from: Loader.java */
    /* loaded from: classes.dex */
    public interface a<D> {
    }

    public b(@NonNull Context context) {
        context.getApplicationContext();
    }

    public final void a() {
        y1.a aVar = (y1.a) this;
        if (aVar.h != null) {
            if (!aVar.f36458c) {
                aVar.f36461f = true;
            }
            if (aVar.f36453i != null) {
                aVar.h.getClass();
                aVar.h = null;
                return;
            }
            aVar.h.getClass();
            y1.a<D>.RunnableC0523a runnableC0523a = aVar.h;
            runnableC0523a.f36467d.set(true);
            if (runnableC0523a.f36465b.cancel(false)) {
                aVar.f36453i = aVar.h;
            }
            aVar.h = null;
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        t.e(this, sb2);
        sb2.append(" id=");
        return f.k(sb2, this.f36456a, "}");
    }
}
