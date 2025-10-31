package androidx.lifecycle;

import androidx.annotation.NonNull;
import androidx.lifecycle.b;
import androidx.lifecycle.k;
import java.util.HashMap;
import java.util.List;

/* compiled from: ReflectiveGenericLifecycleObserver.java */
@Deprecated
/* loaded from: classes.dex */
public final class c0 implements p {

    /* renamed from: a, reason: collision with root package name */
    public final Object f3701a;

    /* renamed from: b, reason: collision with root package name */
    public final b.a f3702b;

    public c0(Object obj) {
        this.f3701a = obj;
        this.f3702b = b.f3693c.b(obj.getClass());
    }

    @Override // androidx.lifecycle.p
    public final void f(@NonNull r rVar, @NonNull k.a aVar) {
        HashMap hashMap = this.f3702b.f3696a;
        List list = (List) hashMap.get(aVar);
        Object obj = this.f3701a;
        b.a.a(list, rVar, aVar, obj);
        b.a.a((List) hashMap.get(k.a.ON_ANY), rVar, aVar, obj);
    }
}
