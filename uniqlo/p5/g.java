package p5;

import android.database.Cursor;
import androidx.work.impl.WorkDatabase;

/* compiled from: PreferenceDao_Impl.java */
/* loaded from: classes.dex */
public final class g implements e {

    /* renamed from: a, reason: collision with root package name */
    public final n4.o f27051a;

    /* renamed from: b, reason: collision with root package name */
    public final f f27052b;

    public g(WorkDatabase workDatabase) {
        this.f27051a = workDatabase;
        this.f27052b = new f(workDatabase);
    }

    @Override // p5.e
    public final Long a(String str) {
        Long l10;
        n4.q C = n4.q.C(1, "SELECT long_value FROM Preference where `key`=?");
        C.o(1, str);
        n4.o oVar = this.f27051a;
        oVar.b();
        Cursor a10 = p4.b.a(oVar, C);
        try {
            if (a10.moveToFirst() && !a10.isNull(0)) {
                l10 = Long.valueOf(a10.getLong(0));
                return l10;
            }
            l10 = null;
            return l10;
        } finally {
            a10.close();
            C.M();
        }
    }

    @Override // p5.e
    public final void b(d dVar) {
        n4.o oVar = this.f27051a;
        oVar.b();
        oVar.c();
        try {
            this.f27052b.f(dVar);
            oVar.n();
        } finally {
            oVar.j();
        }
    }
}
