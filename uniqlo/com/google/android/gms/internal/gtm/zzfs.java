package com.google.android.gms.internal.gtm;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.net.URI;
import java.net.URISyntaxException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import mb.f;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
@VisibleForTesting
/* loaded from: classes.dex */
public final class zzfs {
    public static long zza(String str) {
        if (str == null) {
            return 0L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }

    public static zzaw zzb(zzfb zzfbVar, String str) {
        String str2;
        r.j(zzfbVar);
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        new HashMap();
        try {
            String valueOf = String.valueOf(str);
            if (valueOf.length() != 0) {
                str2 = "?".concat(valueOf);
            } else {
                str2 = new String("?");
            }
            Map a10 = f.a(new URI(str2));
            zzaw zzawVar = new zzaw();
            zzawVar.zzp((String) a10.get("utm_content"));
            zzawVar.zzu((String) a10.get("utm_medium"));
            zzawVar.zzv((String) a10.get("utm_campaign"));
            zzawVar.zzw((String) a10.get("utm_source"));
            zzawVar.zzt((String) a10.get("utm_term"));
            zzawVar.zzs((String) a10.get("utm_id"));
            zzawVar.zzo((String) a10.get("anid"));
            zzawVar.zzr((String) a10.get("gclid"));
            zzawVar.zzq((String) a10.get("dclid"));
            zzawVar.zzn((String) a10.get("aclid"));
            return zzawVar;
        } catch (URISyntaxException e10) {
            zzfbVar.zzS("No valid campaign data found", e10);
            return null;
        }
    }

    public static String zzc(boolean z10) {
        if (true != z10) {
            return "0";
        }
        return "1";
    }

    public static String zzd(Locale locale) {
        if (locale == null) {
            return null;
        }
        String language = locale.getLanguage();
        if (TextUtils.isEmpty(language)) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(language.toLowerCase(locale));
        if (!TextUtils.isEmpty(locale.getCountry())) {
            sb2.append("-");
            sb2.append(locale.getCountry().toLowerCase(locale));
        }
        return sb2.toString();
    }

    public static MessageDigest zze(String str) {
        MessageDigest messageDigest;
        for (int i10 = 0; i10 < 2; i10++) {
            try {
                messageDigest = MessageDigest.getInstance("MD5");
            } catch (NoSuchAlgorithmException unused) {
            }
            if (messageDigest != null) {
                return messageDigest;
            }
        }
        return null;
    }

    public static Map<String, String> zzf(String str) {
        String str2;
        HashMap hashMap = new HashMap();
        for (String str3 : str.split("&")) {
            String[] split = str3.split("=", 3);
            int length = split.length;
            String str4 = null;
            if (length > 1) {
                String str5 = split[0];
                if (TextUtils.isEmpty(split[1])) {
                    str2 = null;
                } else {
                    str2 = split[1];
                }
                hashMap.put(str5, str2);
                if (length == 3 && !TextUtils.isEmpty(split[1]) && !hashMap.containsKey(split[1])) {
                    String str6 = split[1];
                    if (!TextUtils.isEmpty(split[2])) {
                        str4 = split[2];
                    }
                    hashMap.put(str6, str4);
                }
            } else if (length == 1 && split[0].length() != 0) {
                hashMap.put(split[0], null);
            }
        }
        return hashMap;
    }

    public static void zzg(Map<String, String> map, String str, String str2) {
        if (str2 != null && !map.containsKey(str)) {
            map.put(str, str2);
        }
    }

    public static void zzh(Map<String, String> map, String str, Map<String, String> map2) {
        zzg(map, str, map2.get(str));
    }

    public static boolean zzi(Context context, String str, boolean z10) {
        try {
            ActivityInfo receiverInfo = context.getPackageManager().getReceiverInfo(new ComponentName(context, str), 0);
            if (receiverInfo != null && receiverInfo.enabled) {
                if (z10) {
                    if (receiverInfo.exported) {
                        return true;
                    }
                } else {
                    return true;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    public static boolean zzj(double d5, String str) {
        int i10;
        if (d5 > 0.0d && d5 < 100.0d) {
            if (!TextUtils.isEmpty(str)) {
                i10 = 0;
                for (int length = str.length() - 1; length >= 0; length--) {
                    char charAt = str.charAt(length);
                    i10 = ((i10 << 6) & 268435455) + charAt + (charAt << 14);
                    int i11 = i10 >> 21;
                    if ((266338304 & i10) != 0) {
                        i10 ^= i11 & ModuleDescriptor.MODULE_VERSION;
                    }
                }
            } else {
                i10 = 1;
            }
            if (i10 % 10000 >= d5 * 100.0d) {
                return true;
            }
        }
        return false;
    }
}
