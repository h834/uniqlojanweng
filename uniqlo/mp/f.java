package mp;

import com.appsflyer.AppsFlyerProperties;
import java.util.Iterator;
import java.util.List;
import mp.d;

/* compiled from: ClientInterceptors.java */
/* loaded from: classes2.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f23473a = 0;

    /* compiled from: ClientInterceptors.java */
    /* loaded from: classes2.dex */
    public static class b extends mp.b {

        /* renamed from: a, reason: collision with root package name */
        public final mp.b f23474a;

        /* renamed from: b, reason: collision with root package name */
        public final e f23475b;

        public b(mp.b bVar, e eVar) {
            this.f23474a = bVar;
            aj.t.t(eVar, "interceptor");
            this.f23475b = eVar;
        }

        @Override // mp.b
        public final String a() {
            return this.f23474a.a();
        }

        @Override // mp.b
        public final <ReqT, RespT> d<ReqT, RespT> b(g0<ReqT, RespT> g0Var, io.grpc.b bVar) {
            return this.f23475b.a(g0Var, bVar, this.f23474a);
        }
    }

    static {
        new a();
    }

    public static mp.b a(mp.b bVar, List<? extends e> list) {
        aj.t.t(bVar, AppsFlyerProperties.CHANNEL);
        Iterator<? extends e> it = list.iterator();
        while (it.hasNext()) {
            bVar = new b(bVar, it.next());
        }
        return bVar;
    }

    /* compiled from: ClientInterceptors.java */
    /* loaded from: classes2.dex */
    public class a extends d<Object, Object> {
        @Override // mp.d
        public final void b() {
        }

        @Override // mp.d
        public final void c(int i10) {
        }

        @Override // mp.d
        public final void d(Object obj) {
        }

        @Override // mp.d
        public final void a(String str, Throwable th2) {
        }

        @Override // mp.d
        public final void e(d.a<Object> aVar, f0 f0Var) {
        }
    }
}
