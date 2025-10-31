package q5;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import androidx.annotation.NonNull;
import g5.l;

/* compiled from: PackageManagerHelper.java */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public static final String f28124a = g5.l.f("PackageManagerHelper");

    /* JADX WARN: Removed duplicated region for block: B:11:0x0034 A[Catch: Exception -> 0x006e, TryCatch #0 {Exception -> 0x006e, blocks: (B:3:0x0008, B:8:0x0024, B:11:0x0034, B:14:0x0046, B:17:0x0063), top: B:2:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024 A[Catch: Exception -> 0x006e, TryCatch #0 {Exception -> 0x006e, blocks: (B:3:0x0008, B:8:0x0024, B:11:0x0034, B:14:0x0046, B:17:0x0063), top: B:2:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(@NonNull Context context, @NonNull Class<?> cls, boolean z10) {
        boolean z11;
        int i10;
        String str;
        String str2 = "enabled";
        String str3 = f28124a;
        try {
            int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(new ComponentName(context, cls.getName()));
            if (componentEnabledSetting != 0 && componentEnabledSetting == 1) {
                z11 = true;
                if (z10 != z11) {
                    g5.l.d().a(str3, "Skipping component enablement for ".concat(cls.getName()));
                    return;
                }
                PackageManager packageManager = context.getPackageManager();
                ComponentName componentName = new ComponentName(context, cls.getName());
                if (z10) {
                    i10 = 1;
                } else {
                    i10 = 2;
                }
                packageManager.setComponentEnabledSetting(componentName, i10, 1);
                g5.l d5 = g5.l.d();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(cls.getName());
                sb2.append(" ");
                if (z10) {
                    str = "enabled";
                } else {
                    str = "disabled";
                }
                sb2.append(str);
                d5.a(str3, sb2.toString());
                return;
            }
            z11 = false;
            if (z10 != z11) {
            }
        } catch (Exception e10) {
            g5.l d10 = g5.l.d();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(cls.getName());
            sb3.append("could not be ");
            if (!z10) {
                str2 = "disabled";
            }
            sb3.append(str2);
            String sb4 = sb3.toString();
            if (((l.a) d10).f14615c <= 3) {
                Log.d(str3, sb4, e10);
            }
        }
    }
}
