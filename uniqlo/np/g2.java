package np;

import io.grpc.h;
import io.grpc.l;
import java.util.Map;
import np.f2;

/* compiled from: PickFirstLoadBalancerProvider.java */
/* loaded from: classes2.dex */
public final class g2 extends io.grpc.i {

    /* renamed from: b, reason: collision with root package name */
    public static final boolean f24893b;

    static {
        boolean z10;
        if (!wd.j.a(System.getenv("GRPC_EXPERIMENTAL_ENABLE_NEW_PICK_FIRST")) && Boolean.parseBoolean(System.getenv("GRPC_EXPERIMENTAL_ENABLE_NEW_PICK_FIRST"))) {
            z10 = true;
        } else {
            z10 = false;
        }
        f24893b = z10;
    }

    @Override // io.grpc.h.c
    public final io.grpc.h a(h.e eVar) {
        if (f24893b) {
            return new e2(eVar);
        }
        return new f2(eVar);
    }

    @Override // io.grpc.i
    public String b() {
        return "pick_first";
    }

    @Override // io.grpc.i
    public int c() {
        return 5;
    }

    @Override // io.grpc.i
    public boolean d() {
        return true;
    }

    @Override // io.grpc.i
    public l.b e(Map<String, ?> map) {
        try {
            return new l.b(new f2.c(l1.b("shuffleAddressList", map)));
        } catch (RuntimeException e10) {
            return new l.b(mp.l0.f23508n.g(e10).h("Failed parsing configuration for " + b()));
        }
    }
}
