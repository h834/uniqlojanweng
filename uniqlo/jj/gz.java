package jj;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class gz implements dagger.android.a, yq.j, yq.k {

    /* renamed from: a, reason: collision with root package name */
    public static final gz f18687a = new gz();

    /* renamed from: b, reason: collision with root package name */
    public static final gz f18688b = new gz();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yq.j
    public Object apply(Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (n9.b) it.f21784a;
    }

    @Override // dagger.android.a
    public /* bridge */ /* synthetic */ void f(Object obj) {
    }

    @Override // yq.k
    public boolean test(Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return !kotlin.text.n.k(it);
    }
}
