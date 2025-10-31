package p5;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WorkTagDao_Impl.java */
/* loaded from: classes.dex */
public final class y implements x {

    /* renamed from: a, reason: collision with root package name */
    public final n4.o f27107a;

    /* renamed from: b, reason: collision with root package name */
    public final a f27108b;

    /* compiled from: WorkTagDao_Impl.java */
    /* loaded from: classes.dex */
    public class a extends n4.e<w> {
        public a(n4.o oVar) {
            super(oVar);
        }

        @Override // n4.s
        public final String c() {
            return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }

        @Override // n4.e
        public final void e(r4.f fVar, w wVar) {
            w wVar2 = wVar;
            String str = wVar2.f27105a;
            if (str == null) {
                fVar.f0(1);
            } else {
                fVar.o(1, str);
            }
            String str2 = wVar2.f27106b;
            if (str2 == null) {
                fVar.f0(2);
            } else {
                fVar.o(2, str2);
            }
        }
    }

    /* compiled from: WorkTagDao_Impl.java */
    /* loaded from: classes.dex */
    public class b extends n4.s {
        public b(n4.o oVar) {
            super(oVar);
        }

        @Override // n4.s
        public final String c() {
            return "DELETE FROM worktag WHERE work_spec_id=?";
        }
    }

    public y(n4.o oVar) {
        this.f27107a = oVar;
        this.f27108b = new a(oVar);
        new b(oVar);
    }

    @Override // p5.x
    public final ArrayList a(String str) {
        String string;
        n4.q C = n4.q.C(1, "SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?");
        if (str == null) {
            C.f0(1);
        } else {
            C.o(1, str);
        }
        n4.o oVar = this.f27107a;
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

    @Override // p5.x
    public final void c(String id2, Set<String> tags) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(tags, "tags");
        super.c(id2, tags);
    }

    @Override // p5.x
    public final void d(w wVar) {
        n4.o oVar = this.f27107a;
        oVar.b();
        oVar.c();
        try {
            this.f27108b.f(wVar);
            oVar.n();
        } finally {
            oVar.j();
        }
    }
}
