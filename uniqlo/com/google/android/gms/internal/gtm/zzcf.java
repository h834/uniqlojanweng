package com.google.android.gms.internal.gtm;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.util.VisibleForTesting;
import sa.v;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
@VisibleForTesting
/* loaded from: classes.dex */
public final class zzcf extends zzbs {
    private final zzav zza;

    public zzcf(zzbv zzbvVar) {
        super(zzbvVar);
        this.zza = new zzav();
    }

    public final zzav zza() {
        zzW();
        return this.zza;
    }

    @Override // com.google.android.gms.internal.gtm.zzbs
    public final void zzd() {
        String str;
        v zzq = zzq();
        if (zzq.f30683d == null) {
            synchronized (zzq) {
                if (zzq.f30683d == null) {
                    zzav zzavVar = new zzav();
                    PackageManager packageManager = zzq.f30680a.getPackageManager();
                    String packageName = zzq.f30680a.getPackageName();
                    zzavVar.zzi(packageName);
                    zzavVar.zzj(packageManager.getInstallerPackageName(packageName));
                    String str2 = null;
                    try {
                        PackageInfo packageInfo = packageManager.getPackageInfo(zzq.f30680a.getPackageName(), 0);
                        if (packageInfo != null) {
                            CharSequence applicationLabel = packageManager.getApplicationLabel(packageInfo.applicationInfo);
                            if (!TextUtils.isEmpty(applicationLabel)) {
                                packageName = applicationLabel.toString();
                            }
                            str2 = packageInfo.versionName;
                        }
                    } catch (PackageManager.NameNotFoundException unused) {
                        String valueOf = String.valueOf(packageName);
                        if (valueOf.length() != 0) {
                            str = "Error retrieving package info: appName set to ".concat(valueOf);
                        } else {
                            str = new String("Error retrieving package info: appName set to ");
                        }
                        Log.e("GAv4", str);
                    }
                    zzavVar.zzk(packageName);
                    zzavVar.zzl(str2);
                    zzq.f30683d = zzavVar;
                }
            }
        }
        zzq.f30683d.zzc(this.zza);
        zzft zzB = zzB();
        zzB.zzW();
        String str3 = zzB.zzb;
        if (str3 != null) {
            this.zza.zzk(str3);
        }
        zzB.zzW();
        String str4 = zzB.zza;
        if (str4 != null) {
            this.zza.zzl(str4);
        }
    }
}
