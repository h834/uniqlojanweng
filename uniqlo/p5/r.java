package p5;

/* compiled from: WorkProgressDao_Impl.java */
/* loaded from: classes.dex */
public final class r implements q {

    /* renamed from: a, reason: collision with root package name */
    public final n4.o f27066a;

    /* renamed from: b, reason: collision with root package name */
    public final b f27067b;

    /* renamed from: c, reason: collision with root package name */
    public final c f27068c;

    /* compiled from: WorkProgressDao_Impl.java */
    /* loaded from: classes.dex */
    public class a extends n4.e<p> {
        public a(n4.o oVar) {
            super(oVar);
        }

        @Override // n4.s
        public final String c() {
            return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
        }

        @Override // n4.e
        public final void e(r4.f fVar, p pVar) {
            fVar.f0(1);
            byte[] b9 = androidx.work.c.b(null);
            if (b9 == null) {
                fVar.f0(2);
            } else {
                fVar.V(b9, 2);
            }
        }
    }

    /* compiled from: WorkProgressDao_Impl.java */
    /* loaded from: classes.dex */
    public class b extends n4.s {
        public b(n4.o oVar) {
            super(oVar);
        }

        @Override // n4.s
        public final String c() {
            return "DELETE from WorkProgress where work_spec_id=?";
        }
    }

    /* compiled from: WorkProgressDao_Impl.java */
    /* loaded from: classes.dex */
    public class c extends n4.s {
        public c(n4.o oVar) {
            super(oVar);
        }

        @Override // n4.s
        public final String c() {
            return "DELETE FROM WorkProgress";
        }
    }

    public r(n4.o oVar) {
        this.f27066a = oVar;
        new a(oVar);
        this.f27067b = new b(oVar);
        this.f27068c = new c(oVar);
    }

    @Override // p5.q
    public final void a(String str) {
        n4.o oVar = this.f27066a;
        oVar.b();
        b bVar = this.f27067b;
        r4.f a10 = bVar.a();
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
            bVar.d(a10);
        }
    }

    @Override // p5.q
    public final void b() {
        n4.o oVar = this.f27066a;
        oVar.b();
        c cVar = this.f27068c;
        r4.f a10 = cVar.a();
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
