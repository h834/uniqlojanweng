package kq;

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: CompletableConcatArray.java */
/* loaded from: classes2.dex */
public final class a extends bq.b {

    /* renamed from: a, reason: collision with root package name */
    public final bq.d[] f21856a;

    /* compiled from: CompletableConcatArray.java */
    /* renamed from: kq.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0282a extends AtomicInteger implements bq.c {

        /* renamed from: a, reason: collision with root package name */
        public final bq.c f21857a;

        /* renamed from: b, reason: collision with root package name */
        public final bq.d[] f21858b;

        /* renamed from: c, reason: collision with root package name */
        public int f21859c;

        /* renamed from: d, reason: collision with root package name */
        public final gq.e f21860d = new gq.e();

        public C0282a(bq.c cVar, bq.d[] dVarArr) {
            this.f21857a = cVar;
            this.f21858b = dVarArr;
        }

        @Override // bq.c
        public final void a() {
            c();
        }

        @Override // bq.c
        public final void b(dq.b bVar) {
            gq.e eVar = this.f21860d;
            eVar.getClass();
            gq.b.replace(eVar, bVar);
        }

        public final void c() {
            gq.e eVar = this.f21860d;
            if (eVar.a() || getAndIncrement() != 0) {
                return;
            }
            while (!eVar.a()) {
                int i10 = this.f21859c;
                this.f21859c = i10 + 1;
                bq.d[] dVarArr = this.f21858b;
                if (i10 == dVarArr.length) {
                    this.f21857a.a();
                    return;
                } else {
                    dVarArr[i10].b(this);
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // bq.c
        public final void onError(Throwable th2) {
            this.f21857a.onError(th2);
        }
    }

    public a(bq.d[] dVarArr) {
        this.f21856a = dVarArr;
    }

    @Override // bq.b
    public final void e(bq.c cVar) {
        C0282a c0282a = new C0282a(cVar, this.f21856a);
        cVar.b(c0282a.f21860d);
        c0282a.c();
    }
}
