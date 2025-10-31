package com.fastretailing.uqpay.service;

import aj.t;
import android.app.IntentService;
import android.content.Intent;
import cr.f;
import dr.p;
import g9.h;
import h9.n;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xq.a;

/* compiled from: NotificationRegistrationService.kt */
@Metadata
/* loaded from: classes.dex */
public final class NotificationRegistrationService extends IntentService {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f8323c = 0;

    /* renamed from: a, reason: collision with root package name */
    public h f8324a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final a f8325b;

    public NotificationRegistrationService() {
        super("Notification");
        this.f8325b = new a();
    }

    @Override // android.app.IntentService, android.app.Service
    public final void onCreate() {
        t.S(this);
        super.onCreate();
    }

    @Override // android.app.IntentService, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.f8325b.d();
    }

    @Override // android.app.IntentService
    public final void onHandleIntent(Intent intent) {
        if (intent != null) {
            if (intent.getBooleanExtra("register", false)) {
                h hVar = this.f8324a;
                if (hVar != null) {
                    p l10 = hVar.f14693a.G(true).k(sr.a.f31337c).l();
                    f fVar = new f(new n(1));
                    l10.b(fVar);
                    Intrinsics.checkNotNullExpressionValue(fVar, "subscribe(...)");
                    or.a.a(fVar, this.f8325b);
                    return;
                }
                Intrinsics.k("paymentHelper");
                throw null;
            }
            vt.a.f33658a.a("NotificationRegistrationService : onHandleIntent", new Object[0]);
        }
    }
}
