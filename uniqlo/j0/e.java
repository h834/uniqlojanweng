package j0;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Binder;
import android.os.Build;
import android.os.Process;
import androidx.annotation.NonNull;

/* compiled from: PermissionChecker.java */
/* loaded from: classes.dex */
public final class e {
    public static int a(@NonNull Context context, @NonNull String str) {
        boolean z10;
        int c10;
        int myPid = Process.myPid();
        int myUid = Process.myUid();
        String packageName = context.getPackageName();
        if (context.checkPermission(str, myPid, myUid) == -1) {
            return -1;
        }
        String d5 = h0.b.d(str);
        if (d5 != null) {
            if (packageName == null) {
                String[] packagesForUid = context.getPackageManager().getPackagesForUid(myUid);
                if (packagesForUid == null || packagesForUid.length <= 0) {
                    return -1;
                }
                packageName = packagesForUid[0];
            }
            int myUid2 = Process.myUid();
            String packageName2 = context.getPackageName();
            if (myUid2 == myUid && u0.b.a(packageName2, packageName)) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                if (Build.VERSION.SDK_INT >= 29) {
                    AppOpsManager c11 = h0.c.c(context);
                    c10 = h0.c.a(c11, d5, Binder.getCallingUid(), packageName);
                    if (c10 == 0) {
                        c10 = h0.c.a(c11, d5, myUid, h0.c.b(context));
                    }
                } else {
                    c10 = h0.b.c((AppOpsManager) h0.b.a(context, AppOpsManager.class), d5, packageName);
                }
            } else {
                c10 = h0.b.c((AppOpsManager) h0.b.a(context, AppOpsManager.class), d5, packageName);
            }
            if (c10 != 0) {
                return -2;
            }
        }
        return 0;
    }
}
