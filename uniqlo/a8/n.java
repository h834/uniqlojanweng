package a8;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: DevicesDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class n<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f422a;

    public n(i iVar) {
        this.f422a = iVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f422a.f412g = it;
    }
}
