package jj;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class n60 implements dagger.android.a, yq.j {

    /* renamed from: a, reason: collision with root package name */
    public static final n60 f19180a = new n60();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yq.j
    public Object apply(Object obj) {
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<name for destructuring parameter 0>");
        return (kk.a) pair.f21784a;
    }

    @Override // dagger.android.a
    public /* bridge */ /* synthetic */ void f(Object obj) {
    }
}
