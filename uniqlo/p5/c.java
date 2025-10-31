package p5;

import android.database.Cursor;
import java.util.ArrayList;

/* compiled from: DependencyDao_Impl.java */
/* loaded from: classes.dex */
public final class c implements b {

    /* renamed from: a, reason: collision with root package name */
    public final n4.o f27047a;

    /* renamed from: b, reason: collision with root package name */
    public final a f27048b;

    /* compiled from: DependencyDao_Impl.java */
    /* loaded from: classes.dex */
    public class a extends n4.e<p5.a> {
        public a(n4.o oVar) {
            super(oVar);
        }

        @Override // n4.s
        public final String c() {
            return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
        }

        @Override // n4.e
        public final void e(r4.f fVar, p5.a aVar) {
            p5.a aVar2 = aVar;
            String str = aVar2.f27045a;
            if (str == null) {
                fVar.f0(1);
            } else {
                fVar.o(1, str);
            }
            String str2 = aVar2.f27046b;
            if (str2 == null) {
                fVar.f0(2);
            } else {
                fVar.o(2, str2);
            }
        }
    }

    public c(n4.o oVar) {
        this.f27047a = oVar;
        this.f27048b = new a(oVar);
    }

    @Override // p5.b
    public final ArrayList a(String str) {
        String string;
        n4.q C = n4.q.C(1, "SELECT work_spec_id FROM dependency WHERE prerequisite_id=?");
        if (str == null) {
            C.f0(1);
        } else {
            C.o(1, str);
        }
        n4.o oVar = this.f27047a;
        oVar.b();
        Cursor a10 = p4.b.a(oVar, C);
        try {
            ArrayList arrayList = new ArrayList(a10.getCount());
            while (a10.moveToNext()) {
                if (a10.isNull(0)) {
                    string = null;
                } else {
                    string = a10.getString(0);
                }
                arrayList.add(string);
            }
            return arrayList;
        } finally {
            a10.close();
            C.M();
        }
    }

    @Override // p5.b
    public final void b(p5.a aVar) {
        n4.o oVar = this.f27047a;
        oVar.b();
        oVar.c();
        try {
            this.f27048b.f(aVar);
            oVar.n();
        } finally {
            oVar.j();
        }
    }

    @Override // p5.b
    public final boolean c(String str) {
        boolean z10 = true;
        n4.q C = n4.q.C(1, "SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)");
        if (str == null) {
            C.f0(1);
        } else {
            C.o(1, str);
        }
        n4.o oVar = this.f27047a;
        oVar.b();
        Cursor a10 = p4.b.a(oVar, C);
        try {
            boolean z11 = false;
            if (a10.moveToFirst()) {
                if (a10.getInt(0) == 0) {
                    z10 = false;
                }
                z11 = z10;
            }
            return z11;
        } finally {
            a10.close();
            C.M();
        }
    }

    @Override // p5.b
    public final boolean d(String str) {
        boolean z10 = true;
        n4.q C = n4.q.C(1, "SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?");
        if (str == null) {
            C.f0(1);
        } else {
            C.o(1, str);
        }
        n4.o oVar = this.f27047a;
        oVar.b();
        Cursor a10 = p4.b.a(oVar, C);
        try {
            boolean z11 = false;
            if (a10.moveToFirst()) {
                if (a10.getInt(0) == 0) {
                    z10 = false;
                }
                z11 = z10;
            }
            return z11;
        } finally {
            a10.close();
            C.M();
        }
    }
}
