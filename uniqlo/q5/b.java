package q5;

import androidx.work.impl.WorkDatabase;
import h5.l0;
import java.util.UUID;

/* compiled from: CancelWorkRunnable.java */
/* loaded from: classes.dex */
public final class b extends d {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0 f28109b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ UUID f28110c;

    public b(l0 l0Var, UUID uuid) {
        this.f28109b = l0Var;
        this.f28110c = uuid;
    }

    @Override // q5.d
    public final void b() {
        l0 l0Var = this.f28109b;
        WorkDatabase workDatabase = l0Var.f15494c;
        workDatabase.c();
        try {
            d.a(l0Var, this.f28110c.toString());
            workDatabase.n();
            workDatabase.j();
            h5.v.b(l0Var.f15493b, l0Var.f15494c, l0Var.f15496e);
        } catch (Throwable th2) {
            workDatabase.j();
            throw th2;
        }
    }
}
