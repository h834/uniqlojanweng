package np;

import java.io.Closeable;
import java.net.SocketAddress;
import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.ScheduledExecutorService;
import np.c1;

/* compiled from: ClientTransportFactory.java */
/* loaded from: classes2.dex */
public interface v extends Closeable {

    /* compiled from: ClientTransportFactory.java */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public String f25279a = "unknown-authority";

        /* renamed from: b, reason: collision with root package name */
        public io.grpc.a f25280b = io.grpc.a.f17174b;

        /* renamed from: c, reason: collision with root package name */
        public String f25281c;

        /* renamed from: d, reason: collision with root package name */
        public mp.u f25282d;

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (!this.f25279a.equals(aVar.f25279a) || !this.f25280b.equals(aVar.f25280b) || !a7.g.I(this.f25281c, aVar.f25281c) || !a7.g.I(this.f25282d, aVar.f25282d)) {
                return false;
            }
            return true;
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{this.f25279a, this.f25280b, this.f25281c, this.f25282d});
        }
    }

    Collection<Class<? extends SocketAddress>> E0();

    x L(SocketAddress socketAddress, a aVar, c1.f fVar);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    ScheduledExecutorService q0();
}
