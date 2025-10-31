package com.google.firebase.messaging;

import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.appsflyer.AppsFlyerProperties;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ExecutionException;
import of.e;

/* compiled from: GmsRpc.java */
/* loaded from: classes2.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final fe.f f10045a;

    /* renamed from: b, reason: collision with root package name */
    public final q f10046b;

    /* renamed from: c, reason: collision with root package name */
    public final eb.b f10047c;

    /* renamed from: d, reason: collision with root package name */
    public final fg.b<zg.g> f10048d;

    /* renamed from: e, reason: collision with root package name */
    public final fg.b<of.e> f10049e;

    /* renamed from: f, reason: collision with root package name */
    public final gg.c f10050f;

    public n(fe.f fVar, q qVar, fg.b<zg.g> bVar, fg.b<of.e> bVar2, gg.c cVar) {
        fVar.a();
        eb.b bVar3 = new eb.b(fVar.f13782a);
        this.f10045a = fVar;
        this.f10046b = qVar;
        this.f10047c = bVar3;
        this.f10048d = bVar;
        this.f10049e = bVar2;
        this.f10050f = cVar;
    }

    public final Task<String> a(Task<Bundle> task) {
        return task.continueWith(new o.b(5), new a1.d(this, 18));
    }

    public final void b(String str, String str2, Bundle bundle) {
        int i10;
        String str3;
        String str4;
        String str5;
        e.a b9;
        PackageInfo b10;
        bundle.putString("scope", str2);
        bundle.putString("sender", str);
        bundle.putString("subtype", str);
        fe.f fVar = this.f10045a;
        fVar.a();
        bundle.putString("gmp_app_id", fVar.f13784c.f13795b);
        q qVar = this.f10046b;
        synchronized (qVar) {
            if (qVar.f10057d == 0 && (b10 = qVar.b("com.google.android.gms")) != null) {
                qVar.f10057d = b10.versionCode;
            }
            i10 = qVar.f10057d;
        }
        bundle.putString("gmsv", Integer.toString(i10));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        q qVar2 = this.f10046b;
        synchronized (qVar2) {
            if (qVar2.f10055b == null) {
                qVar2.d();
            }
            str3 = qVar2.f10055b;
        }
        bundle.putString("app_ver", str3);
        q qVar3 = this.f10046b;
        synchronized (qVar3) {
            if (qVar3.f10056c == null) {
                qVar3.d();
            }
            str4 = qVar3.f10056c;
        }
        bundle.putString("app_ver_name", str4);
        fe.f fVar2 = this.f10045a;
        fVar2.a();
        try {
            str5 = Base64.encodeToString(MessageDigest.getInstance("SHA-1").digest(fVar2.f13783b.getBytes()), 11);
        } catch (NoSuchAlgorithmException unused) {
            str5 = "[HASH-ERROR]";
        }
        bundle.putString("firebase-app-name-hash", str5);
        try {
            String a10 = ((gg.f) Tasks.await(this.f10050f.a())).a();
            if (!TextUtils.isEmpty(a10)) {
                bundle.putString("Goog-Firebase-Installations-Auth", a10);
            } else {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            }
        } catch (InterruptedException | ExecutionException e10) {
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e10);
        }
        bundle.putString(AppsFlyerProperties.APP_ID, (String) Tasks.await(this.f10050f.getId()));
        bundle.putString("cliv", "fcm-24.0.3");
        of.e eVar = this.f10049e.get();
        zg.g gVar = this.f10048d.get();
        if (eVar != null && gVar != null && (b9 = eVar.b()) != e.a.NONE) {
            bundle.putString("Firebase-Client-Log-Type", Integer.toString(b9.getCode()));
            bundle.putString("Firebase-Client", gVar.a());
        }
    }

    public final Task<Bundle> c(String str, String str2, Bundle bundle) {
        int i10;
        try {
            b(str, str2, bundle);
            eb.b bVar = this.f10047c;
            eb.y yVar = bVar.f12713c;
            int a10 = yVar.a();
            eb.z zVar = eb.z.f12766a;
            if (a10 < 12000000) {
                if (yVar.b() != 0) {
                    return bVar.a(bundle).continueWithTask(zVar, new eb.a0(0, bVar, bundle));
                }
                return Tasks.forException(new IOException("MISSING_INSTANCEID_SERVICE"));
            }
            eb.x a11 = eb.x.a(bVar.f12712b);
            synchronized (a11) {
                i10 = a11.f12762d;
                a11.f12762d = i10 + 1;
            }
            return a11.b(new eb.w(i10, 1, bundle)).continueWith(zVar, a7.g.f348f);
        } catch (InterruptedException | ExecutionException e10) {
            return Tasks.forException(e10);
        }
    }
}
