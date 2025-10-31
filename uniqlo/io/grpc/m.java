package io.grpc;

import io.grpc.l;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Collection;
import java.util.Collections;

/* compiled from: NameResolverProvider.java */
/* loaded from: classes2.dex */
public abstract class m extends l.c {
    public Collection<Class<? extends SocketAddress>> c() {
        return Collections.singleton(InetSocketAddress.class);
    }

    public abstract boolean d();

    public abstract int e();
}
