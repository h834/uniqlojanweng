package com.google.android.gms.internal.gtm;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import com.facebook.stetho.common.Utf8Charset;
import com.facebook.stetho.server.http.HttpStatus;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.common.util.VisibleForTesting;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import mp.t;
import sa.v;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* loaded from: classes.dex */
public final class zzfe extends zzbs {
    private static final byte[] zza = "\n".getBytes();
    private final String zzb;
    private final zzfo zzc;

    public zzfe(zzbv zzbvVar) {
        super(zzbvVar);
        this.zzb = String.format("%s/%s (Linux; U; Android %s; %s; %s Build/%s)", "GoogleAnalytics", zzbt.zza, Build.VERSION.RELEASE, zzfs.zzd(Locale.getDefault()), Build.MODEL, Build.ID);
        this.zzc = new zzfo(zzbvVar.zzr());
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0097 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int zzg(URL url, byte[] bArr) {
        Throwable th2;
        HttpURLConnection httpURLConnection;
        IOException e10;
        OutputStream outputStream;
        r.j(url);
        r.j(bArr);
        int length = bArr.length;
        zzH("POST bytes, url", Integer.valueOf(length), url);
        if (zzbr.zzV()) {
            zzP("Post payload\n", new String(bArr));
        }
        OutputStream outputStream2 = null;
        OutputStream outputStream3 = null;
        outputStream2 = null;
        HttpURLConnection httpURLConnection2 = null;
        try {
            zzo().getPackageName();
            httpURLConnection = zzb(url);
            try {
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setFixedLengthStreamingMode(length);
                httpURLConnection.connect();
                OutputStream outputStream4 = httpURLConnection.getOutputStream();
                try {
                    outputStream4.write(bArr);
                    zzk(httpURLConnection);
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode == 200) {
                        zzs().zzi();
                        responseCode = 200;
                    }
                    zzG("POST status", Integer.valueOf(responseCode));
                    try {
                        outputStream4.close();
                    } catch (IOException e11) {
                        zzK("Error closing http post connection output stream", e11);
                    }
                    httpURLConnection.disconnect();
                    return responseCode;
                } catch (IOException e12) {
                    e10 = e12;
                    outputStream3 = outputStream4;
                    OutputStream outputStream5 = outputStream3;
                    httpURLConnection2 = httpURLConnection;
                    outputStream = outputStream5;
                    try {
                        zzS("Network POST connection error", e10);
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (IOException e13) {
                                zzK("Error closing http post connection output stream", e13);
                            }
                        }
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                            return 0;
                        }
                        return 0;
                    } catch (Throwable th3) {
                        th2 = th3;
                        HttpURLConnection httpURLConnection3 = httpURLConnection2;
                        outputStream2 = outputStream;
                        httpURLConnection = httpURLConnection3;
                        if (outputStream2 != null) {
                            try {
                                outputStream2.close();
                            } catch (IOException e14) {
                                zzK("Error closing http post connection output stream", e14);
                            }
                        }
                        if (httpURLConnection == null) {
                            httpURLConnection.disconnect();
                            throw th2;
                        }
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    outputStream2 = outputStream4;
                    if (outputStream2 != null) {
                    }
                    if (httpURLConnection == null) {
                    }
                }
            } catch (IOException e15) {
                e10 = e15;
            } catch (Throwable th5) {
                th2 = th5;
            }
        } catch (IOException e16) {
            e10 = e16;
            outputStream = null;
        } catch (Throwable th6) {
            th2 = th6;
            httpURLConnection = null;
        }
    }

    private final URL zzh() {
        String str;
        zzw();
        String zzi = zzct.zzi();
        zzw();
        String zzb = zzeu.zzt.zzb();
        if (zzb.length() != 0) {
            str = zzi.concat(zzb);
        } else {
            str = new String(zzi);
        }
        try {
            return new URL(str);
        } catch (MalformedURLException e10) {
            zzK("Error trying to parse the hardcoded host url", e10);
            return null;
        }
    }

    private final URL zzi(zzex zzexVar) {
        String str;
        String concat;
        if (zzexVar.zzh()) {
            zzw();
            String zzi = zzct.zzi();
            zzw();
            String zzj = zzct.zzj();
            if (zzj.length() != 0) {
                concat = zzi.concat(zzj);
            } else {
                str = new String(zzi);
                concat = str;
            }
        } else {
            zzw();
            String zzk = zzct.zzk();
            zzw();
            String zzj2 = zzct.zzj();
            if (zzj2.length() != 0) {
                concat = zzk.concat(zzj2);
            } else {
                str = new String(zzk);
                concat = str;
            }
        }
        try {
            return new URL(concat);
        } catch (MalformedURLException e10) {
            zzK("Error trying to parse the hardcoded host url", e10);
            return null;
        }
    }

    private final URL zzj(zzex zzexVar, String str) {
        String sb2;
        if (zzexVar.zzh()) {
            zzw();
            String zzi = zzct.zzi();
            zzw();
            String zzj = zzct.zzj();
            int length = zzi.length();
            StringBuilder sb3 = new StringBuilder(length + 1 + zzj.length() + str.length());
            sb3.append(zzi);
            sb3.append(zzj);
            sb3.append("?");
            sb3.append(str);
            sb2 = sb3.toString();
        } else {
            zzw();
            String zzk = zzct.zzk();
            zzw();
            String zzj2 = zzct.zzj();
            int length2 = zzk.length();
            StringBuilder sb4 = new StringBuilder(length2 + 1 + zzj2.length() + str.length());
            sb4.append(zzk);
            sb4.append(zzj2);
            sb4.append("?");
            sb4.append(str);
            sb2 = sb4.toString();
        }
        try {
            return new URL(sb2);
        } catch (MalformedURLException e10) {
            zzK("Error trying to parse the hardcoded host url", e10);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0014, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0015, code lost:
    
        zzK("Error closing http connection input stream", r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0018, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void zzk(HttpURLConnection httpURLConnection) {
        InputStream inputStream;
        try {
            inputStream = httpURLConnection.getInputStream();
            try {
                do {
                } while (inputStream.read(new byte[1024]) > 0);
                inputStream.close();
            } catch (Throwable th2) {
                th = th2;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e10) {
                        zzK("Error closing http connection input stream", e10);
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            inputStream = null;
        }
    }

    private static final void zzl(StringBuilder sb2, String str, String str2) {
        if (sb2.length() != 0) {
            sb2.append('&');
        }
        sb2.append(URLEncoder.encode(str, Utf8Charset.NAME));
        sb2.append('=');
        sb2.append(URLEncoder.encode(str2, Utf8Charset.NAME));
    }

    @VisibleForTesting
    public final String zza(zzex zzexVar, boolean z10) {
        String valueOf;
        r.j(zzexVar);
        StringBuilder sb2 = new StringBuilder();
        try {
            for (Map.Entry<String, String> entry : zzexVar.zzg().entrySet()) {
                String key = entry.getKey();
                if (!"ht".equals(key) && !"qt".equals(key) && !"AppUID".equals(key) && !"z".equals(key) && !"_gmsv".equals(key)) {
                    zzl(sb2, key, entry.getValue());
                }
            }
            zzl(sb2, "ht", String.valueOf(zzexVar.zzd()));
            ((t) zzC()).getClass();
            zzl(sb2, "qt", String.valueOf(System.currentTimeMillis() - zzexVar.zzd()));
            zzw();
            if (z10) {
                long zzc = zzexVar.zzc();
                if (zzc != 0) {
                    valueOf = String.valueOf(zzc);
                } else {
                    valueOf = String.valueOf(zzexVar.zzb());
                }
                zzl(sb2, "z", valueOf);
            }
            return sb2.toString();
        } catch (UnsupportedEncodingException e10) {
            zzK("Failed to encode name or value", e10);
            return null;
        }
    }

    @VisibleForTesting
    public final HttpURLConnection zzb(URL url) {
        URLConnection openConnection = url.openConnection();
        if (openConnection instanceof HttpURLConnection) {
            HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
            httpURLConnection.setDefaultUseCaches(false);
            zzw();
            httpURLConnection.setConnectTimeout(zzeu.zzE.zzb().intValue());
            zzw();
            httpURLConnection.setReadTimeout(zzeu.zzF.zzb().intValue());
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setRequestProperty("User-Agent", this.zzb);
            httpURLConnection.setDoInput(true);
            return httpURLConnection;
        }
        throw new IOException("Failed to obtain http connection");
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0316 A[EDGE_INSN: B:122:0x0316->B:123:0x0316 BREAK  A[LOOP:1: B:114:0x0227->B:124:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[LOOP:1: B:114:0x0227->B:124:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01c9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<Long> zzc(List<zzex> list) {
        boolean z10;
        boolean z11;
        HttpURLConnection httpURLConnection;
        int size;
        zzfd zzfdVar;
        Throwable th2;
        HttpURLConnection httpURLConnection2;
        OutputStream outputStream;
        Throwable th3;
        byte[] byteArray;
        int length;
        Integer valueOf;
        long j10;
        int length2;
        String str;
        v.b();
        zzW();
        r.j(list);
        int i10 = 0;
        if (!zzw().zza().isEmpty()) {
            zzfo zzfoVar = this.zzc;
            zzw();
            if (zzfoVar.zzc(zzeu.zzC.zzb().intValue() * 1000)) {
                zzw();
                String zzb = zzeu.zzv.zzb();
                if ("BATCH_BY_SESSION".equalsIgnoreCase(zzb) || "BATCH_BY_TIME".equalsIgnoreCase(zzb) || "BATCH_BY_BRUTE_FORCE".equalsIgnoreCase(zzb) || "BATCH_BY_COUNT".equalsIgnoreCase(zzb) || "BATCH_BY_SIZE".equalsIgnoreCase(zzb)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zzw();
                if (true == "GZIP".equalsIgnoreCase(zzeu.zzw.zzb())) {
                    z11 = true;
                    if (z10) {
                        r.b(!list.isEmpty());
                        zzQ("Uploading batched hits. compression, count", Boolean.valueOf(z11), Integer.valueOf(list.size()));
                        zzfd zzfdVar2 = new zzfd(this);
                        ArrayList arrayList = new ArrayList();
                        for (zzex zzexVar : list) {
                            if (!zzfdVar2.zzb(zzexVar)) {
                                break;
                            }
                            arrayList.add(Long.valueOf(zzexVar.zzb()));
                        }
                        if (zzfdVar2.zza() != 0) {
                            URL zzh = zzh();
                            if (zzh == null) {
                                zzJ("Failed to build batching endpoint url");
                                return Collections.emptyList();
                            }
                            if (z11) {
                                byte[] zzc = zzfdVar2.zzc();
                                r.j(zzc);
                                try {
                                    try {
                                        zzo().getPackageName();
                                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                                        gZIPOutputStream.write(zzc);
                                        gZIPOutputStream.close();
                                        byteArrayOutputStream.close();
                                        byteArray = byteArrayOutputStream.toByteArray();
                                        length = byteArray.length;
                                        valueOf = Integer.valueOf(length);
                                        j10 = length * 100;
                                        length2 = zzc.length;
                                        zzfdVar = zzfdVar2;
                                    } catch (Throwable th4) {
                                        th2 = th4;
                                        httpURLConnection2 = null;
                                        outputStream = null;
                                        if (outputStream != null) {
                                        }
                                        if (httpURLConnection2 != null) {
                                        }
                                    }
                                } catch (IOException e10) {
                                    e = e10;
                                    zzfdVar = zzfdVar2;
                                }
                                try {
                                    zzI("POST compressed size, ratio %, url", valueOf, Long.valueOf(j10 / length2), zzh);
                                    if (length > length2) {
                                        zzT("Compressed payload is larger then uncompressed. compressed, uncompressed", valueOf, Integer.valueOf(length2));
                                    }
                                    if (zzbr.zzV()) {
                                        String str2 = new String(zzc);
                                        if (str2.length() != 0) {
                                            str = "\n".concat(str2);
                                        } else {
                                            str = new String("\n");
                                        }
                                        zzP("Post payload", str);
                                    }
                                    httpURLConnection2 = zzb(zzh);
                                } catch (IOException e11) {
                                    e = e11;
                                    httpURLConnection2 = null;
                                    outputStream = null;
                                    try {
                                        zzS("Network compressed POST connection error", e);
                                        if (outputStream != null) {
                                            try {
                                                outputStream.close();
                                            } catch (IOException e12) {
                                                zzK("Error closing http compressed post connection output stream", e12);
                                            }
                                        }
                                        if (httpURLConnection2 != null) {
                                            httpURLConnection2.disconnect();
                                        }
                                        if (i10 != 200) {
                                        }
                                    } catch (Throwable th5) {
                                        th3 = th5;
                                        th2 = th3;
                                        if (outputStream != null) {
                                            try {
                                                outputStream.close();
                                            } catch (IOException e13) {
                                                zzK("Error closing http compressed post connection output stream", e13);
                                            }
                                        }
                                        if (httpURLConnection2 != null) {
                                            httpURLConnection2.disconnect();
                                            throw th2;
                                        }
                                        throw th2;
                                    }
                                }
                                try {
                                    httpURLConnection2.setDoOutput(true);
                                    httpURLConnection2.addRequestProperty("Content-Encoding", "gzip");
                                    httpURLConnection2.setFixedLengthStreamingMode(length);
                                    httpURLConnection2.connect();
                                    OutputStream outputStream2 = httpURLConnection2.getOutputStream();
                                    try {
                                        outputStream2.write(byteArray);
                                        outputStream2.close();
                                        zzk(httpURLConnection2);
                                        int responseCode = httpURLConnection2.getResponseCode();
                                        if (responseCode == 200) {
                                            zzs().zzi();
                                            responseCode = HttpStatus.HTTP_OK;
                                        }
                                        zzG("POST status", Integer.valueOf(responseCode));
                                        httpURLConnection2.disconnect();
                                        i10 = responseCode;
                                    } catch (IOException e14) {
                                        e = e14;
                                        outputStream = outputStream2;
                                        zzS("Network compressed POST connection error", e);
                                        if (outputStream != null) {
                                        }
                                        if (httpURLConnection2 != null) {
                                        }
                                        if (i10 != 200) {
                                        }
                                    } catch (Throwable th6) {
                                        th3 = th6;
                                        outputStream = outputStream2;
                                        th2 = th3;
                                        if (outputStream != null) {
                                        }
                                        if (httpURLConnection2 != null) {
                                        }
                                    }
                                } catch (IOException e15) {
                                    e = e15;
                                    outputStream = null;
                                    zzS("Network compressed POST connection error", e);
                                    if (outputStream != null) {
                                    }
                                    if (httpURLConnection2 != null) {
                                    }
                                    if (i10 != 200) {
                                    }
                                } catch (Throwable th7) {
                                    th3 = th7;
                                    outputStream = null;
                                }
                            } else {
                                zzfdVar = zzfdVar2;
                                i10 = zzg(zzh, zzfdVar.zzc());
                            }
                            if (i10 != 200) {
                                zzP("Batched upload completed. Hits batched", Integer.valueOf(zzfdVar.zza()));
                                return arrayList;
                            }
                            Integer valueOf2 = Integer.valueOf(i10);
                            zzP("Network error uploading hits. status code", valueOf2);
                            if (zzw().zza().contains(valueOf2)) {
                                zzR("Server instructed the client to stop batching");
                                this.zzc.zzb();
                            }
                            return Collections.emptyList();
                        }
                        return arrayList;
                    }
                    ArrayList arrayList2 = new ArrayList(list.size());
                    Iterator<zzex> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        zzex next = it.next();
                        r.j(next);
                        String zza2 = zza(next, !next.zzh());
                        if (zza2 == null) {
                            zzz().zzb(next, "Error formatting hit for upload");
                        } else {
                            int length3 = zza2.length();
                            zzw();
                            if (length3 <= zzeu.zzu.zzb().intValue()) {
                                URL zzj = zzj(next, zza2);
                                if (zzj == null) {
                                    zzJ("Failed to build collect GET endpoint url");
                                    break;
                                }
                                zzG("GET request", zzj);
                                try {
                                    httpURLConnection = zzb(zzj);
                                    try {
                                        try {
                                            httpURLConnection.connect();
                                            zzk(httpURLConnection);
                                            int responseCode2 = httpURLConnection.getResponseCode();
                                            if (responseCode2 == 200) {
                                                zzs().zzi();
                                                responseCode2 = HttpStatus.HTTP_OK;
                                            }
                                            zzG("GET status", Integer.valueOf(responseCode2));
                                            httpURLConnection.disconnect();
                                            if (responseCode2 != 200) {
                                                break;
                                            }
                                        } catch (Throwable th8) {
                                            th = th8;
                                            if (httpURLConnection != null) {
                                                httpURLConnection.disconnect();
                                            }
                                            throw th;
                                        }
                                    } catch (IOException e16) {
                                        e = e16;
                                        zzS("Network GET connection error", e);
                                        if (httpURLConnection != null) {
                                            httpURLConnection.disconnect();
                                        }
                                        return arrayList2;
                                    }
                                } catch (IOException e17) {
                                    e = e17;
                                    httpURLConnection = null;
                                } catch (Throwable th9) {
                                    th = th9;
                                    httpURLConnection = null;
                                    if (httpURLConnection != null) {
                                    }
                                    throw th;
                                }
                            } else {
                                String zza3 = zza(next, false);
                                if (zza3 == null) {
                                    zzz().zzb(next, "Error formatting hit for POST upload");
                                } else {
                                    byte[] bytes = zza3.getBytes();
                                    int length4 = bytes.length;
                                    zzw();
                                    if (length4 > zzeu.zzz.zzb().intValue()) {
                                        zzz().zzb(next, "Hit payload exceeds size limit");
                                    } else {
                                        URL zzi = zzi(next);
                                        if (zzi == null) {
                                            zzJ("Failed to build collect POST endpoint url");
                                            break;
                                        }
                                        if (zzg(zzi, bytes) != 200) {
                                            break;
                                        }
                                    }
                                }
                            }
                            arrayList2.add(Long.valueOf(next.zzb()));
                            size = arrayList2.size();
                            zzw();
                            if (size < zzct.zzh()) {
                                break;
                            }
                        }
                        arrayList2.add(Long.valueOf(next.zzb()));
                        size = arrayList2.size();
                        zzw();
                        if (size < zzct.zzh()) {
                        }
                    }
                    return arrayList2;
                }
                z11 = false;
                if (z10) {
                }
            }
        }
        z10 = false;
        z11 = false;
        if (z10) {
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzbs
    public final void zzd() {
        zzP("Network initialized. User agent", this.zzb);
    }

    public final boolean zze() {
        NetworkInfo networkInfo;
        v.b();
        zzW();
        try {
            networkInfo = ((ConnectivityManager) zzo().getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (SecurityException unused) {
            networkInfo = null;
        }
        if (networkInfo != null && networkInfo.isConnected()) {
            return true;
        }
        zzO("No network connectivity");
        return false;
    }
}
