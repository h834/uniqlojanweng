package nj;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: NotificationUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class n<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f24455a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f24456b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f24457c;

    public n(boolean z10, o oVar, String str) {
        this.f24455a = z10;
        this.f24456b = oVar;
        this.f24457c = str;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (this.f24455a) {
            return this.f24456b.M2(this.f24457c, false);
        }
        return wq.b.i(it);
    }
}
