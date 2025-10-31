package kj;

import kotlin.jvm.internal.Intrinsics;
import w8.h;

/* compiled from: RemoteModule_ProvideNotificationSettingRemoteFactory.java */
/* loaded from: classes2.dex */
public final class e6 implements lp.b<w8.h> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<h.a> f20973a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<w7.b> f20974b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<w7.a> f20975c;

    public e6(lp.d dVar, lp.d dVar2, lp.d dVar3) {
        this.f20973a = dVar;
        this.f20974b = dVar2;
        this.f20975c = dVar3;
    }

    @Override // wr.a
    public final Object get() {
        h.a api = this.f20973a.get();
        w7.b parameter = this.f20974b.get();
        w7.a apiErrorHandler = this.f20975c.get();
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Intrinsics.checkNotNullParameter(apiErrorHandler, "apiErrorHandler");
        return new w8.i(api, parameter, apiErrorHandler);
    }
}
