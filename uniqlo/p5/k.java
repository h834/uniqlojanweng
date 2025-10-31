package p5;

import android.database.Cursor;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SystemIdInfoDao_Impl.java */
/* loaded from: classes.dex */
public final class k implements j {

    /* renamed from: a, reason: collision with root package name */
    public final n4.o f27056a;

    /* renamed from: b, reason: collision with root package name */
    public final a f27057b;

    /* renamed from: c, reason: collision with root package name */
    public final b f27058c;

    /* renamed from: d, reason: collision with root package name */
    public final c f27059d;

    /* compiled from: SystemIdInfoDao_Impl.java */
    /* loaded from: classes.dex */
    public class a extends n4.e<i> {
        public a(n4.o oVar) {
            super(oVar);
        }

        @Override // n4.s
        public final String c() {
            return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
        }

        @Override // n4.e
        public final void e(r4.f fVar, i iVar) {
            String str = iVar.f27053a;
            if (str == null) {
                fVar.f0(1);
            } else {
                fVar.o(1, str);
            }
            fVar.J(2, r5.f27054b);
            fVar.J(3, r5.f27055c);
        }
    }

    /* compiled from: SystemIdInfoDao_Impl.java */
    /* loaded from: classes.dex */
    public class b extends n4.s {
        public b(n4.o oVar) {
            super(oVar);
        }

        @Override // n4.s
        public final String c() {
            return "DELETE FROM SystemIdInfo where work_spec_id=? AND generation=?";
        }
    }

    /* compiled from: SystemIdInfoDao_Impl.java */
    /* loaded from: classes.dex */
    public class c extends n4.s {
        public c(n4.o oVar) {
            super(oVar);
        }

        @Override // n4.s
        public final String c() {
            return "DELETE FROM SystemIdInfo where work_spec_id=?";
        }
    }

    public k(n4.o oVar) {
        this.f27056a = oVar;
        this.f27057b = new a(oVar);
        this.f27058c = new b(oVar);
        this.f27059d = new c(oVar);
    }

    @Override // p5.j
    public final void a(l id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        super.a(id2);
    }

    @Override // p5.j
    public final ArrayList c() {
        String string;
        n4.q C = n4.q.C(0, "SELECT DISTINCT work_spec_id FROM SystemIdInfo");
        n4.o oVar = this.f27056a;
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

    @Override // p5.j
    public final void d(i iVar) {
        n4.o oVar = this.f27056a;
        oVar.b();
        oVar.c();
        try {
            this.f27057b.f(iVar);
            oVar.n();
        } finally {
            oVar.j();
        }
    }

    @Override // p5.j
    public final i e(int i10, String str) {
        n4.q C = n4.q.C(2, "SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?");
        if (str == null) {
            C.f0(1);
        } else {
            C.o(1, str);
        }
        C.J(2, i10);
        n4.o oVar = this.f27056a;
        oVar.b();
        Cursor a10 = p4.b.a(oVar, C);
        try {
            int a11 = p4.a.a(a10, "work_spec_id");
            int a12 = p4.a.a(a10, "generation");
            int a13 = p4.a.a(a10, "system_id");
            i iVar = null;
            String string = null;
            if (a10.moveToFirst()) {
                if (!a10.isNull(a11)) {
                    string = a10.getString(a11);
                }
                iVar = new i(string, a10.getInt(a12), a10.getInt(a13));
            }
            return iVar;
        } finally {
            a10.close();
            C.M();
        }
    }

    @Override // p5.j
    public final void f(int i10, String str) {
        n4.o oVar = this.f27056a;
        oVar.b();
        b bVar = this.f27058c;
        r4.f a10 = bVar.a();
        if (str == null) {
            a10.f0(1);
        } else {
            a10.o(1, str);
        }
        a10.J(2, i10);
        oVar.c();
        try {
            a10.r();
            oVar.n();
        } finally {
            oVar.j();
            bVar.d(a10);
        }
    }

    @Override // p5.j
    public final i h(l id2) {
        i h;
        Intrinsics.checkNotNullParameter(id2, "id");
        h = super.h(id2);
        return h;
    }

    @Override // p5.j
    public final void i(String str) {
        n4.o oVar = this.f27056a;
        oVar.b();
        c cVar = this.f27059d;
        r4.f a10 = cVar.a();
        if (str == null) {
            a10.f0(1);
        } else {
            a10.o(1, str);
        }
        oVar.c();
        try {
            a10.r();
            oVar.n();
        } finally {
            oVar.j();
            cVar.d(a10);
        }
    }
}
