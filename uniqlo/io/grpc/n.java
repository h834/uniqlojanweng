package io.grpc;

import io.grpc.q;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.logging.Logger;
import xd.o0;
import xd.u;

/* compiled from: NameResolverRegistry.java */
/* loaded from: classes2.dex */
public final class n {

    /* renamed from: d, reason: collision with root package name */
    public static final Logger f17253d = Logger.getLogger(n.class.getName());

    /* renamed from: e, reason: collision with root package name */
    public static n f17254e;

    /* renamed from: a, reason: collision with root package name */
    public String f17255a = "unknown";

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashSet<m> f17256b = new LinkedHashSet<>();

    /* renamed from: c, reason: collision with root package name */
    public u<String, m> f17257c = o0.f35472i;

    /* compiled from: NameResolverRegistry.java */
    /* loaded from: classes2.dex */
    public static final class a implements q.a<m> {
        @Override // io.grpc.q.a
        public final boolean a(m mVar) {
            return mVar.d();
        }

        @Override // io.grpc.q.a
        public final int b(m mVar) {
            return mVar.e();
        }
    }

    public final synchronized void a() {
        HashMap hashMap = new HashMap();
        String str = "unknown";
        Iterator<m> it = this.f17256b.iterator();
        int i10 = Integer.MIN_VALUE;
        while (it.hasNext()) {
            m next = it.next();
            next.a();
            m mVar = (m) hashMap.get("dns");
            if (mVar == null || mVar.e() < next.e()) {
                hashMap.put("dns", next);
            }
            if (i10 < next.e()) {
                i10 = next.e();
                next.a();
                str = "dns";
            }
        }
        this.f17257c = u.d(hashMap);
        this.f17255a = str;
    }
}
