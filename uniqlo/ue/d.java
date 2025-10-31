package ue;

import android.content.Context;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: DevelopmentPlatformProvider.java */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final Context f32499a;

    /* renamed from: b, reason: collision with root package name */
    public a f32500b = null;

    /* compiled from: DevelopmentPlatformProvider.java */
    /* loaded from: classes2.dex */
    public class a {

        /* renamed from: a, reason: collision with root package name */
        public final String f32501a;

        /* renamed from: b, reason: collision with root package name */
        public final String f32502b;

        /* JADX WARN: Removed duplicated region for block: B:18:0x004e  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0060  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public a(d dVar) {
            boolean z10;
            int e10 = xe.g.e(dVar.f32499a, "com.google.firebase.crashlytics.unity_version", "string");
            Context context = dVar.f32499a;
            if (e10 != 0) {
                this.f32501a = "Unity";
                String string = context.getResources().getString(e10);
                this.f32502b = string;
                String k10 = a0.a.k("Unity Editor version is: ", string);
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", k10, null);
                    return;
                }
                return;
            }
            if (context.getAssets() != null) {
                try {
                    InputStream open = context.getAssets().open("flutter_assets/NOTICES.Z");
                    if (open != null) {
                        open.close();
                    }
                    z10 = true;
                } catch (IOException unused) {
                    z10 = false;
                }
                if (!z10) {
                    this.f32501a = "Flutter";
                    this.f32502b = null;
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", "Development platform is: Flutter", null);
                        return;
                    }
                    return;
                }
                this.f32501a = null;
                this.f32502b = null;
                return;
            }
            z10 = false;
            if (!z10) {
            }
        }
    }

    public d(Context context) {
        this.f32499a = context;
    }
}
