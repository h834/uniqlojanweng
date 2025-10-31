package p5;

import android.database.Cursor;
import java.util.ArrayList;

/* compiled from: WorkNameDao_Impl.java */
/* loaded from: classes.dex */
public final class o implements n {

    /* renamed from: a, reason: collision with root package name */
    public final n4.o f27064a;

    /* renamed from: b, reason: collision with root package name */
    public final a f27065b;

    /* compiled from: WorkNameDao_Impl.java */
    /* loaded from: classes.dex */
    public class a extends n4.e<m> {
        public a(n4.o oVar) {
            super(oVar);
        }

        @Override // n4.s
        public final String c() {
            return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
        }

        @Override // n4.e
        public final void e(r4.f fVar, m mVar) {
            m mVar2 = mVar;
            String str = mVar2.f27062a;
            if (str == null) {
                fVar.f0(1);
            } else {
                fVar.o(1, str);
            }
            String str2 = mVar2.f27063b;
            if (str2 == null) {
                fVar.f0(2);
            } else {
                fVar.o(2, str2);
            }
        }
    }

    public o(n4.o oVar) {
        this.f27064a = oVar;
        this.f27065b = new a(oVar);
    }

    @Override // p5.n
    public final void a(m mVar) {
        n4.o oVar = this.f27064a;
        oVar.b();
        oVar.c();
        try {
            this.f27065b.f(mVar);
            oVar.n();
        } finally {
            oVar.j();
        }
    }

    @Override // p5.n
    public final ArrayList b(String str) {
        String string;
        n4.q C = n4.q.C(1, "SELECT name FROM workname WHERE work_spec_id=?");
        if (str == null) {
            C.f0(1);
        } else {
            C.o(1, str);
        }
        n4.o oVar = this.f27064a;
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
}
