package np;

import io.grpc.l;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.net.URI;
import java.util.Collection;
import java.util.Collections;

/* compiled from: DnsNameResolverProvider.java */
/* loaded from: classes2.dex */
public final class j0 extends io.grpc.m {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean f24954a;

    static {
        boolean z10 = false;
        try {
            Class.forName("android.app.Application", false, j0.class.getClassLoader());
            z10 = true;
        } catch (Exception unused) {
        }
        f24954a = z10;
    }

    @Override // io.grpc.l.c
    public final i0 b(URI uri, l.a aVar) {
        if ("dns".equals(uri.getScheme())) {
            String path = uri.getPath();
            aj.t.t(path, "targetPath");
            aj.t.p(path.startsWith("/"), "the path component (%s) of the target (%s) must start with '/'", path, uri);
            String substring = path.substring(1);
            uri.getAuthority();
            return new i0(substring, aVar, v0.f25297p, new wd.q(), f24954a);
        }
        return null;
    }

    @Override // io.grpc.m
    public Collection<Class<? extends SocketAddress>> c() {
        return Collections.singleton(InetSocketAddress.class);
    }

    @Override // io.grpc.m
    public boolean d() {
        return true;
    }

    @Override // io.grpc.m
    public int e() {
        return 5;
    }

    @Override // io.grpc.l.c
    public final void a() {
    }
}
