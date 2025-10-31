package fh;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Process;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SessionEvents.kt */
/* loaded from: classes2.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final y f13984a = new y();

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final lf.d f13985b;

    static {
        lf.e eVar = new lf.e();
        eVar.a(x.class, g.f13901a);
        eVar.a(e0.class, h.f13911a);
        eVar.a(j.class, e.f13883a);
        eVar.a(b.class, d.f13871a);
        eVar.a(a.class, c.f13863a);
        eVar.a(r.class, f.f13894a);
        eVar.f22419d = true;
        lf.d dVar = new lf.d(eVar);
        Intrinsics.checkNotNullExpressionValue(dVar, "JsonDataEncoderBuilder()…lues(true)\n      .build()");
        f13985b = dVar;
    }

    @NotNull
    public static b a(@NotNull fe.f firebaseApp) {
        String str;
        Object obj;
        boolean z10;
        Intrinsics.checkNotNullParameter(firebaseApp, "firebaseApp");
        firebaseApp.a();
        Context context = firebaseApp.f13782a;
        Intrinsics.checkNotNullExpressionValue(context, "firebaseApp.applicationContext");
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String valueOf = String.valueOf(packageInfo.getLongVersionCode());
        firebaseApp.a();
        String str2 = firebaseApp.f13784c.f13795b;
        Intrinsics.checkNotNullExpressionValue(str2, "firebaseApp.options.applicationId");
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        String RELEASE = Build.VERSION.RELEASE;
        Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
        q qVar = q.LOG_ENVIRONMENT_PROD;
        Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
        String str3 = packageInfo.versionName;
        if (str3 == null) {
            str = valueOf;
        } else {
            str = str3;
        }
        String MANUFACTURER = Build.MANUFACTURER;
        Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
        firebaseApp.a();
        Intrinsics.checkNotNullExpressionValue(context, "firebaseApp.applicationContext");
        Intrinsics.checkNotNullParameter(context, "context");
        int myPid = Process.myPid();
        Iterator it = s.a(context).iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                if (((r) obj).f13945b == myPid) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        r rVar = (r) obj;
        if (rVar == null) {
            rVar = new r(myPid, 0, s.b(), false);
        }
        firebaseApp.a();
        Intrinsics.checkNotNullExpressionValue(context, "firebaseApp.applicationContext");
        return new b(str2, MODEL, RELEASE, qVar, new a(packageName, str, valueOf, MANUFACTURER, rVar, s.a(context)));
    }
}
