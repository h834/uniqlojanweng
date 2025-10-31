package xe;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: DataCollectionArbiter.java */
/* loaded from: classes2.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    public final SharedPreferences f35541a;

    /* renamed from: b, reason: collision with root package name */
    public final fe.f f35542b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f35543c;

    /* renamed from: d, reason: collision with root package name */
    public TaskCompletionSource<Void> f35544d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f35545e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f35546f;

    /* renamed from: g, reason: collision with root package name */
    public Boolean f35547g;
    public final TaskCompletionSource<Void> h;

    public a0(fe.f fVar) {
        Boolean bool;
        Object obj = new Object();
        this.f35543c = obj;
        this.f35544d = new TaskCompletionSource<>();
        this.f35545e = false;
        this.f35546f = false;
        this.h = new TaskCompletionSource<>();
        fVar.a();
        Context context = fVar.f13782a;
        this.f35542b = fVar;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.crashlytics", 0);
        this.f35541a = sharedPreferences;
        if (sharedPreferences.contains("firebase_crashlytics_collection_enabled")) {
            this.f35546f = false;
            bool = Boolean.valueOf(sharedPreferences.getBoolean("firebase_crashlytics_collection_enabled", true));
        } else {
            bool = null;
        }
        this.f35547g = bool == null ? a(context) : bool;
        synchronized (obj) {
            if (b()) {
                this.f35544d.trySetResult(null);
                this.f35545e = true;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Boolean a(Context context) {
        Boolean bool;
        PackageManager packageManager;
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            packageManager = context.getPackageManager();
        } catch (PackageManager.NameNotFoundException e10) {
            Log.e("FirebaseCrashlytics", "Could not read data collection permission from manifest", e10);
        }
        if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("firebase_crashlytics_collection_enabled")) {
            bool = Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_crashlytics_collection_enabled"));
            if (bool != null) {
                this.f35546f = false;
                return null;
            }
            this.f35546f = true;
            return Boolean.valueOf(Boolean.TRUE.equals(bool));
        }
        bool = null;
        if (bool != null) {
        }
    }

    public final synchronized boolean b() {
        boolean z10;
        Boolean bool = this.f35547g;
        if (bool != null) {
            z10 = bool.booleanValue();
        } else {
            try {
                z10 = this.f35542b.j();
            } catch (IllegalStateException unused) {
                z10 = false;
            }
        }
        c(z10);
        return z10;
    }

    public final void c(boolean z10) {
        String str;
        String str2;
        if (z10) {
            str = "ENABLED";
        } else {
            str = "DISABLED";
        }
        if (this.f35547g == null) {
            str2 = "global Firebase setting";
        } else if (this.f35546f) {
            str2 = "firebase_crashlytics_collection_enabled manifest flag";
        } else {
            str2 = "API";
        }
        boolean z11 = false;
        String format = String.format("Crashlytics automatic data collection %s by %s.", str, str2);
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            z11 = true;
        }
        if (z11) {
            Log.d("FirebaseCrashlytics", format, null);
        }
    }
}
