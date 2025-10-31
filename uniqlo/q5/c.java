package q5;

import androidx.work.impl.WorkDatabase;
import h5.l0;
import java.util.Iterator;

/* compiled from: CancelWorkRunnable.java */
/* loaded from: classes.dex */
public final class c extends d {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0 f28111b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f28112c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f28113d = false;

    public c(l0 l0Var, String str) {
        this.f28111b = l0Var;
        this.f28112c = str;
    }

    @Override // q5.d
    public final void b() {
        l0 l0Var = this.f28111b;
        WorkDatabase workDatabase = l0Var.f15494c;
        workDatabase.c();
        try {
            Iterator it = workDatabase.u().q(this.f28112c).iterator();
            while (it.hasNext()) {
                d.a(l0Var, (String) it.next());
            }
            workDatabase.n();
            workDatabase.j();
            if (this.f28113d) {
                h5.v.b(l0Var.f15493b, l0Var.f15494c, l0Var.f15496e);
            }
        } catch (Throwable th2) {
            workDatabase.j();
            throw th2;
        }
    }
}
