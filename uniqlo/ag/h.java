package ag;

import android.app.Application;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: DataCollectionHelper.java */
/* loaded from: classes2.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final u0 f890a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f891b;

    public h(fe.f fVar, u0 u0Var, nf.d dVar) {
        this.f890a = u0Var;
        this.f891b = new AtomicBoolean(fVar.j());
        dVar.a(new nf.b() { // from class: ag.g
            @Override // nf.b
            public final void a(nf.a aVar) {
                h.this.getClass();
                aVar.getClass();
                throw null;
            }
        });
    }

    public final boolean a() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        ApplicationInfo applicationInfo2;
        Bundle bundle2;
        u0 u0Var = this.f890a;
        fe.f fVar = u0Var.f962a;
        fVar.a();
        boolean z10 = false;
        if (((Application) fVar.f13782a).getSharedPreferences("com.google.firebase.inappmessaging", 0).contains("auto_init")) {
            fe.f fVar2 = u0Var.f962a;
            fVar2.a();
            SharedPreferences sharedPreferences = ((Application) fVar2.f13782a).getSharedPreferences("com.google.firebase.inappmessaging", 0);
            if (!sharedPreferences.contains("auto_init")) {
                return true;
            }
            return sharedPreferences.getBoolean("auto_init", true);
        }
        fe.f fVar3 = u0Var.f962a;
        fVar3.a();
        Application application = (Application) fVar3.f13782a;
        try {
            PackageManager packageManager = application.getPackageManager();
            if (packageManager != null && (applicationInfo2 = packageManager.getApplicationInfo(application.getPackageName(), 128)) != null && (bundle2 = applicationInfo2.metaData) != null) {
                if (bundle2.containsKey("firebase_inapp_messaging_auto_data_collection_enabled")) {
                    z10 = true;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        if (z10) {
            fe.f fVar4 = u0Var.f962a;
            fVar4.a();
            Application application2 = (Application) fVar4.f13782a;
            try {
                PackageManager packageManager2 = application2.getPackageManager();
                if (packageManager2 == null || (applicationInfo = packageManager2.getApplicationInfo(application2.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_inapp_messaging_auto_data_collection_enabled")) {
                    return true;
                }
                return applicationInfo.metaData.getBoolean("firebase_inapp_messaging_auto_data_collection_enabled");
            } catch (PackageManager.NameNotFoundException unused2) {
                return true;
            }
        }
        return this.f891b.get();
    }
}
