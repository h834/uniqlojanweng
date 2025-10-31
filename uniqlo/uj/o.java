package uj;

import gk.o;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NotificationSettingsUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class o<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f32659a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f32660b;

    public o(l lVar, int i10) {
        this.f32659a = lVar;
        this.f32660b = i10;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        l lVar = this.f32659a;
        lVar.f32653i.c(Integer.valueOf(this.f32660b));
        lVar.C5(new gk.o(it, null, o.a.NOTIFICATION_SETTING_UPDATE, null, o.c.UNDEFINED, 10));
    }
}
