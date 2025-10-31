package com.google.firebase.messaging;

import java.util.HashMap;
import mf.g;

/* compiled from: ProtoEncoderDoNotUse.java */
/* loaded from: classes2.dex */
public abstract class s {

    /* renamed from: a, reason: collision with root package name */
    public static final mf.g f10060a;

    static {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        lf.a aVar = g.a.f23192a;
        hashMap.put(s.class, c.f9971a);
        hashMap2.remove(s.class);
        hashMap.put(lg.b.class, b.f9964a);
        hashMap2.remove(lg.b.class);
        hashMap.put(lg.a.class, a.f9944a);
        hashMap2.remove(lg.a.class);
        f10060a = new mf.g(new HashMap(hashMap), new HashMap(hashMap2), aVar);
    }

    public abstract lg.b a();
}
