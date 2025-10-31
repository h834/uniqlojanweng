package ng;

import ac.g;
import ah.h;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import androidx.activity.l;
import ba.i;
import com.google.firebase.perf.config.RemoteConfigManager;
import com.google.firebase.perf.session.SessionManager;
import fe.f;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: FirebasePerformance.java */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: e, reason: collision with root package name */
    public static final rg.a f24417e = rg.a.d();

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f24418a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public final fg.b<h> f24419b;

    /* renamed from: c, reason: collision with root package name */
    public final gg.c f24420c;

    /* renamed from: d, reason: collision with root package name */
    public final fg.b<i> f24421d;

    public c(f fVar, fg.b<h> bVar, gg.c cVar, fg.b<i> bVar2, RemoteConfigManager remoteConfigManager, pg.a aVar, SessionManager sessionManager) {
        Bundle bundle;
        com.google.firebase.perf.util.e eVar;
        boolean j10;
        this.f24419b = bVar;
        this.f24420c = cVar;
        this.f24421d = bVar2;
        if (fVar == null) {
            new com.google.firebase.perf.util.e(new Bundle());
            return;
        }
        xg.d dVar = xg.d.A;
        dVar.f35713d = fVar;
        fVar.a();
        fe.h hVar = fVar.f13784c;
        dVar.f35724x = hVar.f13800g;
        dVar.f35715f = cVar;
        dVar.f35716i = bVar2;
        dVar.f35718q.execute(new l(dVar, 20));
        fVar.a();
        Context context = fVar.f13782a;
        try {
            bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
        } catch (PackageManager.NameNotFoundException | NullPointerException e10) {
            Log.d("isEnabled", "No perf enable meta data found " + e10.getMessage());
            bundle = null;
        }
        if (bundle != null) {
            eVar = new com.google.firebase.perf.util.e(bundle);
        } else {
            eVar = new com.google.firebase.perf.util.e();
        }
        remoteConfigManager.setFirebaseRemoteConfigProvider(bVar);
        aVar.f27466b = eVar;
        pg.a.f27463d.f29678b = com.google.firebase.perf.util.l.a(context);
        aVar.f27467c.b(context);
        sessionManager.setApplicationContext(context);
        Boolean g4 = aVar.g();
        rg.a aVar2 = f24417e;
        if (aVar2.f29678b) {
            if (g4 != null) {
                j10 = g4.booleanValue();
            } else {
                j10 = f.d().j();
            }
            if (j10) {
                fVar.a();
                String format = String.format("Firebase Performance Monitoring is successfully initialized! In a minute, visit the Firebase console to view your data: %s", String.format("%s/trends?utm_source=%s&utm_medium=%s", g.p(hVar.f13800g, context.getPackageName()), "perf-android-sdk", "android-ide"));
                if (aVar2.f29678b) {
                    aVar2.f29677a.getClass();
                    Log.i("FirebasePerformance", format);
                }
            }
        }
    }
}
