package rt;

import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.ResponseBody;

/* compiled from: HttpServiceMethod.java */
/* loaded from: classes2.dex */
public abstract class i<ResponseT, ReturnT> extends b0<ReturnT> {

    /* renamed from: a, reason: collision with root package name */
    public final y f30094a;

    /* renamed from: b, reason: collision with root package name */
    public final Call.Factory f30095b;

    /* renamed from: c, reason: collision with root package name */
    public final f<ResponseBody, ResponseT> f30096c;

    /* compiled from: HttpServiceMethod.java */
    /* loaded from: classes2.dex */
    public static final class a<ResponseT, ReturnT> extends i<ResponseT, ReturnT> {

        /* renamed from: d, reason: collision with root package name */
        public final rt.c<ResponseT, ReturnT> f30097d;

        public a(y yVar, Call.Factory factory, f<ResponseBody, ResponseT> fVar, rt.c<ResponseT, ReturnT> cVar) {
            super(yVar, factory, fVar);
            this.f30097d = cVar;
        }

        @Override // rt.i
        public final Object c(r rVar, Object[] objArr) {
            return this.f30097d.b(rVar);
        }
    }

    /* compiled from: HttpServiceMethod.java */
    /* loaded from: classes2.dex */
    public static final class b<ResponseT> extends i<ResponseT, Object> {

        /* renamed from: d, reason: collision with root package name */
        public final rt.c<ResponseT, rt.b<ResponseT>> f30098d;

        /* renamed from: e, reason: collision with root package name */
        public final boolean f30099e;

        public b(y yVar, Call.Factory factory, f fVar, rt.c cVar) {
            super(yVar, factory, fVar);
            this.f30098d = cVar;
            this.f30099e = false;
        }

        @Override // rt.i
        public final Object c(r rVar, Object[] objArr) {
            Object s10;
            rt.b bVar = (rt.b) this.f30098d.b(rVar);
            cs.a frame = (cs.a) objArr[objArr.length - 1];
            try {
                if (this.f30099e) {
                    ws.m mVar = new ws.m(1, ds.b.c(frame));
                    mVar.v(new l(bVar));
                    bVar.C(new n(mVar));
                    s10 = mVar.s();
                    if (s10 == ds.a.COROUTINE_SUSPENDED) {
                        Intrinsics.checkNotNullParameter(frame, "frame");
                    }
                } else {
                    ws.m mVar2 = new ws.m(1, ds.b.c(frame));
                    mVar2.v(new k(bVar));
                    bVar.C(new m(mVar2));
                    s10 = mVar2.s();
                    if (s10 == ds.a.COROUTINE_SUSPENDED) {
                        Intrinsics.checkNotNullParameter(frame, "frame");
                    }
                }
                return s10;
            } catch (Exception e10) {
                return q.a(e10, frame);
            }
        }
    }

    /* compiled from: HttpServiceMethod.java */
    /* loaded from: classes2.dex */
    public static final class c<ResponseT> extends i<ResponseT, Object> {

        /* renamed from: d, reason: collision with root package name */
        public final rt.c<ResponseT, rt.b<ResponseT>> f30100d;

        public c(y yVar, Call.Factory factory, f<ResponseBody, ResponseT> fVar, rt.c<ResponseT, rt.b<ResponseT>> cVar) {
            super(yVar, factory, fVar);
            this.f30100d = cVar;
        }

        @Override // rt.i
        public final Object c(r rVar, Object[] objArr) {
            rt.b bVar = (rt.b) this.f30100d.b(rVar);
            cs.a frame = (cs.a) objArr[objArr.length - 1];
            try {
                ws.m mVar = new ws.m(1, ds.b.c(frame));
                mVar.v(new o(bVar));
                bVar.C(new p(mVar));
                Object s10 = mVar.s();
                if (s10 == ds.a.COROUTINE_SUSPENDED) {
                    Intrinsics.checkNotNullParameter(frame, "frame");
                }
                return s10;
            } catch (Exception e10) {
                return q.a(e10, frame);
            }
        }
    }

    public i(y yVar, Call.Factory factory, f<ResponseBody, ResponseT> fVar) {
        this.f30094a = yVar;
        this.f30095b = factory;
        this.f30096c = fVar;
    }

    @Override // rt.b0
    public final ReturnT a(Object[] objArr) {
        return (ReturnT) c(new r(this.f30094a, objArr, this.f30095b, this.f30096c), objArr);
    }

    public abstract Object c(r rVar, Object[] objArr);
}
