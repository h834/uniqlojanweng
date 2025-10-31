package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Log;
import java.util.List;

/* compiled from: Metadata.java */
/* loaded from: classes2.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final Context f10054a;

    /* renamed from: b, reason: collision with root package name */
    public String f10055b;

    /* renamed from: c, reason: collision with root package name */
    public String f10056c;

    /* renamed from: d, reason: collision with root package name */
    public int f10057d;

    /* renamed from: e, reason: collision with root package name */
    public int f10058e = 0;

    public q(Context context) {
        this.f10054a = context;
    }

    public static String a(fe.f fVar) {
        fVar.a();
        String str = fVar.f13784c.f13798e;
        if (str != null) {
            return str;
        }
        fVar.a();
        String str2 = fVar.f13784c.f13795b;
        if (!str2.startsWith("1:")) {
            return str2;
        }
        String[] split = str2.split(":");
        if (split.length < 2) {
            return null;
        }
        String str3 = split[1];
        if (str3.isEmpty()) {
            return null;
        }
        return str3;
    }

    public final PackageInfo b(String str) {
        try {
            return this.f10054a.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e10) {
            Log.w("FirebaseMessaging", "Failed to find package " + e10);
            return null;
        }
    }

    public final boolean c() {
        int i10;
        synchronized (this) {
            i10 = this.f10058e;
            if (i10 == 0) {
                PackageManager packageManager = this.f10054a.getPackageManager();
                if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
                    Log.e("FirebaseMessaging", "Google Play services missing or without correct permission.");
                    i10 = 0;
                } else {
                    Intent intent = new Intent("com.google.iid.TOKEN_REQUEST");
                    intent.setPackage("com.google.android.gms");
                    List<ResolveInfo> queryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
                    if (queryBroadcastReceivers != null && queryBroadcastReceivers.size() > 0) {
                        this.f10058e = 2;
                    } else {
                        Log.w("FirebaseMessaging", "Failed to resolve IID implementation package, falling back");
                        this.f10058e = 2;
                    }
                    i10 = 2;
                }
            }
        }
        if (i10 == 0) {
            return false;
        }
        return true;
    }

    public final synchronized void d() {
        PackageInfo b9 = b(this.f10054a.getPackageName());
        if (b9 != null) {
            this.f10055b = Integer.toString(b9.versionCode);
            this.f10056c = b9.versionName;
        }
    }
}
