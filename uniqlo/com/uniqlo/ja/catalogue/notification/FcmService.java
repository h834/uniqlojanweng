package com.uniqlo.ja.catalogue.notification;

import aj.t;
import androidx.work.c;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.x;
import dr.p;
import g5.e;
import g5.o;
import g9.h;
import h5.l0;
import h9.q;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import q8.w;
import xq.b;

/* compiled from: FcmService.kt */
@Metadata
/* loaded from: classes2.dex */
public final class FcmService extends FirebaseMessagingService {

    /* renamed from: a, reason: collision with root package name */
    public w f10643a;

    /* renamed from: b, reason: collision with root package name */
    public h f10644b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final xq.a f10645c = new xq.a();

    public final void c(String tag, HashMap hashMap) {
        vt.a.f33658a.a("Start Job : " + tag + " , extras : " + hashMap, new Object[0]);
        o.a aVar = new o.a(FcmWorker.class);
        Intrinsics.checkNotNullParameter(tag, "tag");
        aVar.f14625c.add(tag);
        c.a aVar2 = new c.a();
        aVar2.a(hashMap);
        c inputData = new c(aVar2.f5992a);
        c.b(inputData);
        Intrinsics.checkNotNullExpressionValue(inputData, "build(...)");
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        aVar.f14624b.f27073e = inputData;
        o a10 = aVar.a();
        l0 c10 = l0.c(getApplicationContext());
        e eVar = e.REPLACE;
        c10.getClass();
        c10.b(tag, eVar, Collections.singletonList(a10));
    }

    @Override // android.app.Service
    public final void onCreate() {
        t.S(this);
        super.onCreate();
    }

    @Override // com.google.firebase.messaging.EnhancedIntentService, android.app.Service
    public final void onDestroy() {
        this.f10645c.d();
        super.onDestroy();
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public final void onMessageReceived(@NotNull x remoteMessage) {
        Intrinsics.checkNotNullParameter(remoteMessage, "remoteMessage");
        Intrinsics.checkNotNullExpressionValue(remoteMessage.X(), "getData(...)");
        boolean z10 = true;
        if (!((w.h) r0).isEmpty()) {
            Map<String, String> X = remoteMessage.X();
            Intrinsics.checkNotNullExpressionValue(X, "getData(...)");
            Intrinsics.checkNotNullParameter(X, "<this>");
            JSONObject jSONObject = new JSONObject(X);
            HashMap hashMap = new HashMap();
            hashMap.put("message data", jSONObject.toString());
            c("firebase message job", hashMap);
            w wVar = this.f10643a;
            if (wVar != null) {
                p l10 = wVar.L(true).l();
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                Objects.requireNonNull(timeUnit, "unit is null");
                cr.e eVar = new cr.e();
                l10.b(eVar);
                if (eVar.getCount() != 0) {
                    try {
                        if (!eVar.await(200L, timeUnit)) {
                            eVar.f11257d = true;
                            b bVar = eVar.f11256c;
                            if (bVar != null) {
                                bVar.dispose();
                            }
                            z10 = false;
                            vt.a.f33658a.a("Finished saving time to receive push notification: " + z10, new Object[0]);
                            return;
                        }
                    } catch (InterruptedException e10) {
                        eVar.f11257d = true;
                        b bVar2 = eVar.f11256c;
                        if (bVar2 != null) {
                            bVar2.dispose();
                        }
                        throw nr.e.c(e10);
                    }
                }
                Throwable th2 = eVar.f11255b;
                if (th2 != null) {
                    throw nr.e.c(th2);
                }
                vt.a.f33658a.a("Finished saving time to receive push notification: " + z10, new Object[0]);
                return;
            }
            Intrinsics.k("commonPreferencesDataManager");
            throw null;
        }
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public final void onNewToken(@NotNull String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        HashMap hashMap = new HashMap();
        hashMap.put("registration token", token);
        h hVar = this.f10644b;
        if (hVar != null) {
            Intrinsics.checkNotNullParameter(token, "token");
            q qVar = hVar.f14693a;
            qVar.getClass();
            Intrinsics.checkNotNullParameter(token, "token");
            qVar.f15696f = token;
            c("firebase token job", hashMap);
            return;
        }
        Intrinsics.k("paymentHelper");
        throw null;
    }
}
