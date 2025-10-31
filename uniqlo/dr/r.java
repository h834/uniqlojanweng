package dr;

import io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: CompletableResumeNext.java */
/* loaded from: classes2.dex */
public final class r extends wq.b {

    /* renamed from: a, reason: collision with root package name */
    public final wq.d f12315a;

    /* renamed from: b, reason: collision with root package name */
    public final yq.j<? super Throwable, ? extends wq.d> f12316b;

    /* compiled from: CompletableResumeNext.java */
    /* loaded from: classes2.dex */
    public static final class a extends AtomicReference<xq.b> implements wq.c, xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.c f12317a;

        /* renamed from: b, reason: collision with root package name */
        public final yq.j<? super Throwable, ? extends wq.d> f12318b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f12319c;

        public a(wq.c cVar, yq.j<? super Throwable, ? extends wq.d> jVar) {
            this.f12317a = cVar;
            this.f12318b = jVar;
        }

        @Override // wq.c, wq.h
        public final void a() {
            this.f12317a.a();
        }

        @Override // wq.c
        public final void b(xq.b bVar) {
            zq.b.replace(this, bVar);
        }

        @Override // xq.b
        public final void dispose() {
            zq.b.dispose(this);
        }

        @Override // wq.c
        public final void onError(Throwable th2) {
            boolean z10 = this.f12319c;
            wq.c cVar = this.f12317a;
            if (z10) {
                cVar.onError(th2);
                return;
            }
            this.f12319c = true;
            try {
                wq.d apply = this.f12318b.apply(th2);
                Objects.requireNonNull(apply, "The errorMapper returned a null CompletableSource");
                apply.b(this);
            } catch (Throwable th3) {
                fe.b.o(th3);
                cVar.onError(new CompositeException(th2, th3));
            }
        }
    }

    public r(wq.d dVar, yq.j<? super Throwable, ? extends wq.d> jVar) {
        this.f12315a = dVar;
        this.f12316b = jVar;
    }

    @Override // wq.b
    public final void n(wq.c cVar) {
        a aVar = new a(cVar, this.f12316b);
        cVar.b(aVar);
        this.f12315a.b(aVar);
    }
}
