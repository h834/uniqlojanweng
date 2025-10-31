package com.google.android.gms.internal.gtm;

import android.text.TextUtils;
import com.google.android.gms.common.util.VisibleForTesting;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.Locale;
import ra.a;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
@VisibleForTesting
/* loaded from: classes.dex */
public final class zzbi extends zzbs {
    public static boolean zza;
    private a.C0408a zzb;
    private final zzfo zzc;
    private String zzd;
    private boolean zze;
    private final Object zzf;

    public zzbi(zzbv zzbvVar) {
        super(zzbvVar);
        this.zze = false;
        this.zzf = new Object();
        this.zzc = new zzfo(zzbvVar.zzr());
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0159, code lost:
    
        if (r0 == false) goto L85;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003e A[Catch: all -> 0x0173, TryCatch #2 {, blocks: (B:3:0x0001, B:5:0x000b, B:8:0x0012, B:9:0x002e, B:12:0x0036, B:15:0x015b, B:16:0x003e, B:17:0x0048, B:34:0x015e, B:84:0x016e, B:86:0x0034, B:89:0x001c, B:91:0x0020, B:93:0x0028, B:94:0x016f, B:19:0x0049, B:64:0x004e, B:66:0x0066, B:69:0x007a, B:70:0x0083, B:72:0x0088, B:77:0x0091, B:22:0x00a5, B:27:0x00b4, B:29:0x00c2, B:30:0x00cd, B:31:0x00d1, B:35:0x00c7, B:36:0x00d4, B:38:0x00de, B:39:0x00e8, B:40:0x00e3, B:41:0x00b0, B:42:0x00f2, B:44:0x0100, B:45:0x010b, B:47:0x0115, B:49:0x0117, B:51:0x011f, B:53:0x0121, B:55:0x0129, B:56:0x013b, B:58:0x0149, B:59:0x0154, B:60:0x0158, B:61:0x014e, B:62:0x0105, B:67:0x00a0), top: B:2:0x0001, inners: #3, #4, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0034 A[Catch: all -> 0x0173, TryCatch #2 {, blocks: (B:3:0x0001, B:5:0x000b, B:8:0x0012, B:9:0x002e, B:12:0x0036, B:15:0x015b, B:16:0x003e, B:17:0x0048, B:34:0x015e, B:84:0x016e, B:86:0x0034, B:89:0x001c, B:91:0x0020, B:93:0x0028, B:94:0x016f, B:19:0x0049, B:64:0x004e, B:66:0x0066, B:69:0x007a, B:70:0x0083, B:72:0x0088, B:77:0x0091, B:22:0x00a5, B:27:0x00b4, B:29:0x00c2, B:30:0x00cd, B:31:0x00d1, B:35:0x00c7, B:36:0x00d4, B:38:0x00de, B:39:0x00e8, B:40:0x00e3, B:41:0x00b0, B:42:0x00f2, B:44:0x0100, B:45:0x010b, B:47:0x0115, B:49:0x0117, B:51:0x011f, B:53:0x0121, B:55:0x0129, B:56:0x013b, B:58:0x0149, B:59:0x0154, B:60:0x0158, B:61:0x014e, B:62:0x0105, B:67:0x00a0), top: B:2:0x0001, inners: #3, #4, #7 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final synchronized a.C0408a zzc() {
        a.C0408a c0408a;
        String str;
        String str2;
        IOException e10;
        FileInputStream openFileInput;
        byte[] bArr;
        int read;
        String str3;
        String str4;
        boolean zzf;
        String str5;
        String str6;
        if (this.zzc.zzc(1000L)) {
            this.zzc.zzb();
            String str7 = null;
            try {
                try {
                    c0408a = a.a(zzo());
                } catch (Exception e11) {
                    if (!zza) {
                        zza = true;
                        zzS("Error getting advertiser id", e11);
                    }
                    c0408a = null;
                    a.C0408a c0408a2 = this.zzb;
                    if (c0408a == null) {
                    }
                    if (!TextUtils.isEmpty(str)) {
                    }
                    this.zzb = c0408a;
                    return this.zzb;
                }
            } catch (IllegalStateException unused) {
                zzR("IllegalStateException getting Ad Id Info. If you would like to see Audience reports, please ensure that you have added '<meta-data android:name=\"com.google.android.gms.version\" android:value=\"@integer/google_play_services_version\" />' to your application manifest file. See http://goo.gl/naFqQk for details.");
                c0408a = null;
                a.C0408a c0408a22 = this.zzb;
                if (c0408a == null) {
                }
                if (!TextUtils.isEmpty(str)) {
                }
                this.zzb = c0408a;
                return this.zzb;
            }
            a.C0408a c0408a222 = this.zzb;
            if (c0408a == null) {
                str = null;
            } else {
                str = c0408a.f29601a;
            }
            if (!TextUtils.isEmpty(str)) {
                String zzb = zzv().zzb();
                synchronized (this.zzf) {
                    try {
                        if (!this.zze) {
                            try {
                                openFileInput = zzo().openFileInput("gaClientIdData");
                                bArr = new byte[128];
                                read = openFileInput.read(bArr, 0, 128);
                            } catch (FileNotFoundException unused2) {
                            } catch (IOException e12) {
                                str2 = null;
                                e10 = e12;
                            }
                            if (openFileInput.available() > 0) {
                                zzR("Hash file seems corrupted, deleting it.");
                                openFileInput.close();
                                zzo().deleteFile("gaClientIdData");
                            } else if (read <= 0) {
                                zzO("Hash file is empty.");
                                openFileInput.close();
                            } else {
                                str2 = new String(bArr, 0, read);
                                try {
                                    openFileInput.close();
                                } catch (FileNotFoundException unused3) {
                                } catch (IOException e13) {
                                    e10 = e13;
                                    zzS("Error reading Hash file, deleting it", e10);
                                    zzo().deleteFile("gaClientIdData");
                                }
                                str7 = str2;
                            }
                            this.zzd = str7;
                            this.zze = true;
                        } else if (TextUtils.isEmpty(this.zzd)) {
                            if (c0408a222 != null) {
                                str7 = c0408a222.f29601a;
                            }
                            if (str7 == null) {
                                String valueOf = String.valueOf(str);
                                String valueOf2 = String.valueOf(zzb);
                                if (valueOf2.length() != 0) {
                                    str6 = valueOf.concat(valueOf2);
                                } else {
                                    str6 = new String(valueOf);
                                }
                                zzf = zzf(str6);
                            } else {
                                String valueOf3 = String.valueOf(zzb);
                                if (valueOf3.length() != 0) {
                                    str5 = str7.concat(valueOf3);
                                } else {
                                    str5 = new String(str7);
                                }
                                this.zzd = zze(str5);
                            }
                        }
                        String valueOf4 = String.valueOf(str);
                        String valueOf5 = String.valueOf(zzb);
                        if (valueOf5.length() != 0) {
                            str3 = valueOf4.concat(valueOf5);
                        } else {
                            str3 = new String(valueOf4);
                        }
                        String zze = zze(str3);
                        if (!TextUtils.isEmpty(zze)) {
                            if (!zze.equals(this.zzd)) {
                                if (!TextUtils.isEmpty(this.zzd)) {
                                    zzO("Resetting the client id because Advertising Id changed.");
                                    zzb = zzv().zze();
                                    zzP("New client Id", zzb);
                                }
                                String valueOf6 = String.valueOf(str);
                                String valueOf7 = String.valueOf(zzb);
                                if (valueOf7.length() != 0) {
                                    str4 = valueOf6.concat(valueOf7);
                                } else {
                                    str4 = new String(valueOf6);
                                }
                                zzf = zzf(str4);
                            }
                        } else {
                            zzJ("Failed to reset client id on adid change. Not using adid");
                            this.zzb = new a.C0408a("", false);
                        }
                    } finally {
                    }
                }
            }
            this.zzb = c0408a;
        }
        return this.zzb;
    }

    private static String zze(String str) {
        MessageDigest zze = zzfs.zze("MD5");
        if (zze == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, zze.digest(str.getBytes())));
    }

    private final boolean zzf(String str) {
        try {
            String zze = zze(str);
            zzO("Storing hashed adid.");
            FileOutputStream openFileOutput = zzo().openFileOutput("gaClientIdData", 0);
            openFileOutput.write(zze.getBytes());
            openFileOutput.close();
            this.zzd = zze;
            return true;
        } catch (IOException e10) {
            zzK("Error creating hash file", e10);
            return false;
        }
    }

    public final String zza() {
        String str;
        zzW();
        a.C0408a zzc = zzc();
        if (zzc != null) {
            str = zzc.f29601a;
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str;
    }

    public final boolean zzb() {
        zzW();
        a.C0408a zzc = zzc();
        if (zzc == null || zzc.f29602b) {
            return false;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.gtm.zzbs
    public final void zzd() {
    }
}
