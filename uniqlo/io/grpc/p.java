package io.grpc;

import io.grpc.q;
import java.util.Comparator;

/* compiled from: ServiceProviders.java */
/* loaded from: classes2.dex */
public final class p implements Comparator<Object> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q.a f17300a;

    public p(q.a aVar) {
        this.f17300a = aVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        q.a aVar = this.f17300a;
        int b9 = aVar.b(obj) - aVar.b(obj2);
        if (b9 != 0) {
            return b9;
        }
        return obj.getClass().getName().compareTo(obj2.getClass().getName());
    }
}
