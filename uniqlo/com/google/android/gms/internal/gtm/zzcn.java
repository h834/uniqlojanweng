package com.google.android.gms.internal.gtm;

import android.content.Context;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.common.util.VisibleForTesting;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* loaded from: classes.dex */
public final class zzcn extends zzbs {
    private volatile String zza;
    private Future<String> zzb;

    public zzcn(zzbv zzbvVar) {
        super(zzbvVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0053, code lost:
    
        if (r4 == null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0047, code lost:
    
        r4.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x004b, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0056, code lost:
    
        zzK("Failed to close clientId writing stream", r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0045, code lost:
    
        if (r4 == null) goto L25;
     */
    @VisibleForTesting
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String zzf() {
        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
        try {
            Context context = zzq().f30680a;
            r.f(lowerCase);
            r.i("ClientId should be saved from worker thread");
            FileOutputStream fileOutputStream = null;
            try {
                try {
                    zzP("Storing clientId", lowerCase);
                    fileOutputStream = context.openFileOutput("gaClientId", 0);
                    fileOutputStream.write(lowerCase.getBytes());
                    try {
                        fileOutputStream.close();
                    } catch (IOException e10) {
                        zzK("Failed to close clientId writing stream", e10);
                    }
                    return lowerCase;
                } catch (FileNotFoundException e11) {
                    zzK("Error creating clientId file", e11);
                } catch (IOException e12) {
                    zzK("Error writing to clientId file", e12);
                }
                return "0";
            } catch (Throwable th2) {
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException e13) {
                        zzK("Failed to close clientId writing stream", e13);
                    }
                }
                throw th2;
            }
        } catch (Exception e14) {
            zzK("Error saving clientId file", e14);
            return "0";
        }
    }

    public final String zzb() {
        String str;
        zzW();
        synchronized (this) {
            if (this.zza == null) {
                this.zzb = zzq().a(new zzcl(this));
            }
            Future<String> future = this.zzb;
            if (future != null) {
                try {
                    this.zza = future.get();
                } catch (InterruptedException e10) {
                    zzS("ClientId loading or generation was interrupted", e10);
                    this.zza = "0";
                } catch (ExecutionException e11) {
                    zzK("Failed to load or generate client id", e11);
                    this.zza = "0";
                }
                if (this.zza == null) {
                    this.zza = "0";
                }
                zzP("Loaded clientId", this.zza);
                this.zzb = null;
            }
            str = this.zza;
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0080 A[Catch: IOException -> 0x0084, TRY_ENTER, TRY_LEAVE, TryCatch #4 {IOException -> 0x0084, blocks: (B:10:0x002e, B:25:0x0041, B:39:0x006c, B:35:0x0080), top: B:2:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006c A[Catch: IOException -> 0x0084, TRY_ENTER, TRY_LEAVE, TryCatch #4 {IOException -> 0x0084, blocks: (B:10:0x002e, B:25:0x0041, B:39:0x006c, B:35:0x0080), top: B:2:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0074 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0080 -> B:13:0x0088). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x006a -> B:11:0x0088). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x006c -> B:11:0x0088). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x0085 -> B:11:0x0088). Please report as a decompilation issue!!! */
    @VisibleForTesting
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String zzc() {
        Throwable th2;
        IOException e10;
        FileInputStream fileInputStream;
        IOException iOException;
        String str = "gaClientId";
        Context context = zzq().f30680a;
        r.i("ClientId should be loaded from worker thread");
        String str2 = null;
        str2 = null;
        str2 = null;
        str2 = null;
        str2 = null;
        str2 = null;
        str2 = null;
        FileInputStream fileInputStream2 = null;
        try {
        } catch (IOException e11) {
            zzK("Failed to close client id reading stream", e11);
            str = e11;
        }
        try {
            try {
                fileInputStream = context.openFileInput("gaClientId");
                try {
                    byte[] bArr = new byte[36];
                    int read = fileInputStream.read(bArr, 0, 36);
                    if (fileInputStream.available() > 0) {
                        zzR("clientId file seems corrupted, deleting it.");
                        fileInputStream.close();
                        context.deleteFile("gaClientId");
                        fileInputStream.close();
                        str = str;
                    } else if (read < 14) {
                        zzR("clientId file is empty, deleting it.");
                        fileInputStream.close();
                        context.deleteFile("gaClientId");
                        fileInputStream.close();
                        str = str;
                    } else {
                        fileInputStream.close();
                        String str3 = new String(bArr, 0, read);
                        zzP("Read client id from disk", str3);
                        try {
                            fileInputStream.close();
                            iOException = str;
                        } catch (IOException e12) {
                            zzK("Failed to close client id reading stream", e12);
                            iOException = e12;
                        }
                        str2 = str3;
                        str = iOException;
                    }
                } catch (FileNotFoundException unused) {
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    if (str2 == null) {
                    }
                } catch (IOException e13) {
                    e10 = e13;
                    zzK("Error reading client id file, deleting it", e10);
                    context.deleteFile(str);
                    str = str;
                    if (fileInputStream != null) {
                        fileInputStream.close();
                        str = str;
                    }
                    if (str2 == null) {
                    }
                }
            } catch (Throwable th3) {
                th2 = th3;
                fileInputStream2 = fileInputStream;
                if (fileInputStream2 != null) {
                    try {
                        fileInputStream2.close();
                    } catch (IOException e14) {
                        zzK("Failed to close client id reading stream", e14);
                    }
                }
                throw th2;
            }
        } catch (FileNotFoundException unused2) {
            fileInputStream = null;
            if (fileInputStream != null) {
            }
            if (str2 == null) {
            }
        } catch (IOException e15) {
            e10 = e15;
            fileInputStream = null;
            zzK("Error reading client id file, deleting it", e10);
            context.deleteFile(str);
            str = str;
            if (fileInputStream != null) {
            }
            if (str2 == null) {
            }
        } catch (Throwable th4) {
            th2 = th4;
            if (fileInputStream2 != null) {
            }
            throw th2;
        }
        if (str2 == null) {
            return zzf();
        }
        return str2;
    }

    public final String zze() {
        synchronized (this) {
            this.zza = null;
            this.zzb = zzq().a(new zzcm(this));
        }
        return zzb();
    }

    @Override // com.google.android.gms.internal.gtm.zzbs
    public final void zzd() {
    }
}
