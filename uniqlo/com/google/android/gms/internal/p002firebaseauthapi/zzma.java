package com.google.android.gms.internal.p002firebaseauthapi;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.util.Log;
import java.io.CharConversionException;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStoreException;
import java.security.ProviderException;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public final class zzma {
    private static final Object zza = new Object();
    private static final String zzb = "zzma";
    private zzcc zzc;

    /* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
    /* loaded from: classes.dex */
    public static final class zza {
        private Context zza = null;
        private String zzb = null;
        private String zzc = null;
        private String zzd = null;
        private zzbg zze = null;
        private boolean zzf = true;
        private zzbu zzg = null;
        private zzvu zzh = null;
        private zzcc zzi;

        private static zzcc zza(byte[] bArr) {
            return zzcc.zza(zzbh.zza(zzbf.zza(bArr)));
        }

        private final zzbg zzb() {
            zzma.zzd();
            zzmf zzmfVar = new zzmf();
            try {
                boolean zzc = zzmf.zzc(this.zzd);
                try {
                    return zzmfVar.zza(this.zzd);
                } catch (GeneralSecurityException | ProviderException e10) {
                    if (zzc) {
                        Log.w(zzma.zzb, "cannot use Android Keystore, it'll be disabled", e10);
                        return null;
                    }
                    throw new KeyStoreException(String.format("the master key %s exists but is unusable", this.zzd), e10);
                }
            } catch (GeneralSecurityException | ProviderException e11) {
                Log.w(zzma.zzb, "cannot use Android Keystore, it'll be disabled", e11);
                return null;
            }
        }

        public final zza zza(zzvu zzvuVar) {
            this.zzh = zzvuVar;
            return this;
        }

        public final zza zza(String str) {
            if (str.startsWith("android-keystore://")) {
                if (this.zzf) {
                    this.zzd = str;
                    return this;
                }
                throw new IllegalArgumentException("cannot call withMasterKeyUri() after calling doNotUseKeystore()");
            }
            throw new IllegalArgumentException("key URI must start with android-keystore://");
        }

        private final zzcc zzb(byte[] bArr) {
            try {
                this.zze = new zzmf().zza(this.zzd);
                try {
                    return zzcc.zza(zzbt.zza(zzbf.zza(bArr), this.zze, new byte[0]));
                } catch (IOException | GeneralSecurityException e10) {
                    try {
                        return zza(bArr);
                    } catch (IOException unused) {
                        throw e10;
                    }
                }
            } catch (GeneralSecurityException | ProviderException e11) {
                try {
                    zzcc zza = zza(bArr);
                    Log.w(zzma.zzb, "cannot use Android Keystore, it'll be disabled", e11);
                    return zza;
                } catch (IOException unused2) {
                    throw e11;
                }
            }
        }

        public final zza zza(Context context, String str, String str2) {
            if (context != null) {
                this.zza = context;
                this.zzb = str;
                this.zzc = str2;
                return this;
            }
            throw new IllegalArgumentException("need an Android context");
        }

        public final synchronized zzma zza() {
            zzma zzmaVar;
            if (this.zzb != null) {
                zzvu zzvuVar = this.zzh;
                if (zzvuVar != null && this.zzg == null) {
                    this.zzg = zzbu.zza(zzcp.zza(zzvuVar.zzk()));
                }
                synchronized (zzma.zza) {
                    byte[] zzb = zzb(this.zza, this.zzb, this.zzc);
                    if (zzb == null) {
                        if (this.zzd != null) {
                            this.zze = zzb();
                        }
                        zzbu zzbuVar = this.zzg;
                        if (zzbuVar != null) {
                            zzbt zza = zzbt.zza(zzbuVar);
                            zzma.zza(zza, new zzmh(this.zza, this.zzb, this.zzc), this.zze);
                            this.zzi = zzcc.zza(zza);
                        } else {
                            throw new GeneralSecurityException("cannot read or generate keyset");
                        }
                    } else if (this.zzd != null) {
                        zzma.zzd();
                        this.zzi = zzb(zzb);
                    } else {
                        this.zzi = zza(zzb);
                    }
                    zzmaVar = new zzma(this);
                }
            } else {
                throw new IllegalArgumentException("keysetName cannot be null");
            }
            return zzmaVar;
        }

        private static byte[] zzb(Context context, String str, String str2) {
            SharedPreferences sharedPreferences;
            if (str != null) {
                Context applicationContext = context.getApplicationContext();
                if (str2 == null) {
                    sharedPreferences = PreferenceManager.getDefaultSharedPreferences(applicationContext);
                } else {
                    sharedPreferences = applicationContext.getSharedPreferences(str2, 0);
                }
                try {
                    String string = sharedPreferences.getString(str, null);
                    if (string == null) {
                        return null;
                    }
                    return zzyt.zza(string);
                } catch (ClassCastException | IllegalArgumentException unused) {
                    throw new CharConversionException(String.format("can't read keyset; the pref value %s is not a valid hex string", str));
                }
            }
            throw new IllegalArgumentException("keysetName cannot be null");
        }
    }

    public static /* synthetic */ boolean zzd() {
        return true;
    }

    public final synchronized zzbt zza() {
        return this.zzc.zza();
    }

    private zzma(zza zzaVar) {
        new zzmh(zzaVar.zza, zzaVar.zzb, zzaVar.zzc);
        this.zzc = zzaVar.zzi;
    }

    public static /* synthetic */ void zza(zzbt zzbtVar, zzce zzceVar, zzbg zzbgVar) {
        try {
            if (zzbgVar != null) {
                zzbtVar.zza(zzceVar, zzbgVar, new byte[0]);
            } else {
                zzcf.zza(zzbtVar, zzceVar, zzbq.zza());
            }
        } catch (IOException e10) {
            throw new GeneralSecurityException(e10);
        }
    }
}
