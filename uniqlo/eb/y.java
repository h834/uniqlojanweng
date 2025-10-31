package eb;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Log;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-cloud-messaging@@17.2.0 */
/* loaded from: classes.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public final Context f12763a;

    /* renamed from: b, reason: collision with root package name */
    public int f12764b;

    /* renamed from: c, reason: collision with root package name */
    public int f12765c = 0;

    public y(Context context) {
        this.f12763a = context;
    }

    public final synchronized int a() {
        PackageInfo packageInfo;
        if (this.f12764b == 0) {
            try {
                packageInfo = ob.c.a(this.f12763a).b(0, "com.google.android.gms");
            } catch (PackageManager.NameNotFoundException e10) {
                Log.w("Metadata", "Failed to find package ".concat(e10.toString()));
                packageInfo = null;
            }
            if (packageInfo != null) {
                this.f12764b = packageInfo.versionCode;
            }
        }
        return this.f12764b;
    }

    public final synchronized int b() {
        int i10 = this.f12765c;
        if (i10 != 0) {
            return i10;
        }
        Context context = this.f12763a;
        PackageManager packageManager = context.getPackageManager();
        if (ob.c.a(context).f25769a.getPackageManager().checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
            Log.e("Metadata", "Google Play services missing or without correct permission.");
            return 0;
        }
        Intent intent = new Intent("com.google.iid.TOKEN_REQUEST");
        intent.setPackage("com.google.android.gms");
        List<ResolveInfo> queryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
        if (queryBroadcastReceivers != null && !queryBroadcastReceivers.isEmpty()) {
            this.f12765c = 2;
            return 2;
        }
        Log.w("Metadata", "Failed to resolve IID implementation package, falling back");
        this.f12765c = 2;
        return 2;
    }
}
