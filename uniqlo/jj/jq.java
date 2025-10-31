package jj;

import java.util.List;
import java.util.TreeMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class jq implements dagger.android.a, yq.j, lh.m, yq.b, yq.k {

    /* renamed from: a, reason: collision with root package name */
    public static final jq f18883a = new jq();

    /* renamed from: b, reason: collision with root package name */
    public static final jq f18884b = new jq();

    /* renamed from: c, reason: collision with root package name */
    public static final jq f18885c = new jq();

    @Override // yq.b
    public Object apply(Object obj, Object obj2) {
        return new Pair(obj, obj2);
    }

    @Override // dagger.android.a
    public /* bridge */ /* synthetic */ void f(Object obj) {
    }

    @Override // yq.k
    public boolean test(Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if ((!it.isEmpty()) && it.get(0) != null) {
            return true;
        }
        return false;
    }

    @Override // lh.m
    public Object w() {
        return new TreeMap();
    }

    @Override // yq.j
    public Object apply(Object obj) {
        zm.a it = (zm.a) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return wq.p.f(Boolean.valueOf(it.G));
    }
}
