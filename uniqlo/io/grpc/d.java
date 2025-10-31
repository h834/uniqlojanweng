package io.grpc;

import aj.t;
import io.grpc.a;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: EquivalentAddressGroup.java */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: d, reason: collision with root package name */
    public static final a.b<String> f17203d = new a.b<>("io.grpc.EquivalentAddressGroup.ATTR_AUTHORITY_OVERRIDE");

    /* renamed from: a, reason: collision with root package name */
    public final List<SocketAddress> f17204a;

    /* renamed from: b, reason: collision with root package name */
    public final a f17205b;

    /* renamed from: c, reason: collision with root package name */
    public final int f17206c;

    public d(List<SocketAddress> list, a aVar) {
        t.n("addrs is empty", !list.isEmpty());
        List<SocketAddress> unmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        this.f17204a = unmodifiableList;
        t.t(aVar, "attrs");
        this.f17205b = aVar;
        this.f17206c = unmodifiableList.hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        List<SocketAddress> list = this.f17204a;
        if (list.size() != dVar.f17204a.size()) {
            return false;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (!list.get(i10).equals(dVar.f17204a.get(i10))) {
                return false;
            }
        }
        if (this.f17205b.equals(dVar.f17205b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f17206c;
    }

    public final String toString() {
        return "[" + this.f17204a + "/" + this.f17205b + "]";
    }

    public d(SocketAddress socketAddress) {
        this(Collections.singletonList(socketAddress), a.f17174b);
    }
}
