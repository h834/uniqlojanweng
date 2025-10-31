package androidx.media3.exoplayer.drm;

import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.datasource.HttpDataSource;
import androidx.media3.datasource.a;
import androidx.media3.datasource.c;
import androidx.media3.exoplayer.drm.f;
import com.facebook.stetho.server.http.HttpHeaders;
import d2.y;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import xd.o0;

/* compiled from: HttpMediaDrmCallback.java */
/* loaded from: classes.dex */
public final class h implements i {

    /* renamed from: a, reason: collision with root package name */
    public final a.InterfaceC0040a f4669a;

    /* renamed from: b, reason: collision with root package name */
    public final String f4670b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f4671c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f4672d;

    public h(String str, boolean z10, c.a aVar) {
        boolean z11;
        if (z10 && TextUtils.isEmpty(str)) {
            z11 = false;
        } else {
            z11 = true;
        }
        ac.g.c(z11);
        this.f4669a = aVar;
        this.f4670b = str;
        this.f4671c = z10;
        this.f4672d = new HashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0070 A[Catch: all -> 0x00b8, TRY_LEAVE, TryCatch #0 {all -> 0x00b8, blocks: (B:5:0x0035, B:16:0x003f, B:25:0x0070, B:34:0x00ba, B:35:0x0052, B:37:0x0056, B:39:0x0060, B:41:0x0066), top: B:15:0x003f, outer: #5, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ba A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] b(a.InterfaceC0040a interfaceC0040a, String str, byte[] bArr, Map<String, String> map) {
        int i10;
        Map<String, List<String>> map2;
        List<String> list;
        String str2;
        e2.h hVar = new e2.h(interfaceC0040a.a());
        Collections.emptyMap();
        Uri parse = Uri.parse(str);
        ac.g.k(parse, "The uri must be set.");
        String str3 = "The uri must be set.";
        e2.d dVar = new e2.d(parse, 0L, 2, bArr, map, 0L, -1L, null, 1, null);
        int i11 = 0;
        int i12 = 0;
        e2.d dVar2 = dVar;
        while (true) {
            try {
                e2.c cVar = new e2.c(hVar, dVar2);
                try {
                    byte[] T = y.T(cVar);
                    try {
                        cVar.close();
                    } catch (IOException unused) {
                    }
                    return T;
                } catch (HttpDataSource.InvalidResponseCodeException e10) {
                    try {
                        int i13 = e10.f4341d;
                        if ((i13 == 307 || i13 == 308) && i12 < 5) {
                            i10 = 1;
                        } else {
                            i10 = i11;
                        }
                        if (i10 != 0 && (map2 = e10.f4342e) != null && (list = map2.get("Location")) != null && !list.isEmpty()) {
                            str2 = list.get(i11);
                            if (str2 == null) {
                                int i14 = i12 + 1;
                                long j10 = dVar2.f12413b;
                                int i15 = dVar2.f12414c;
                                byte[] bArr2 = dVar2.f12415d;
                                Map<String, String> map3 = dVar2.f12416e;
                                long j11 = dVar2.f12417f;
                                long j12 = dVar2.f12418g;
                                String str4 = dVar2.h;
                                int i16 = dVar2.f12419i;
                                Object obj = dVar2.f12420j;
                                Uri parse2 = Uri.parse(str2);
                                String str5 = str3;
                                ac.g.k(parse2, str5);
                                e2.d dVar3 = new e2.d(parse2, j10, i15, bArr2, map3, j11, j12, str4, i16, obj);
                                int i17 = y.f11361a;
                                try {
                                    cVar.close();
                                } catch (IOException unused2) {
                                }
                                str3 = str5;
                                dVar2 = dVar3;
                                i11 = 0;
                                i12 = i14;
                            } else {
                                throw e10;
                            }
                        }
                        str2 = null;
                        if (str2 == null) {
                        }
                    } catch (Throwable th2) {
                        int i18 = y.f11361a;
                        try {
                            cVar.close();
                        } catch (IOException unused3) {
                        }
                        throw th2;
                    }
                }
            } catch (Exception e11) {
                Uri uri = hVar.f12425c;
                uri.getClass();
                throw new MediaDrmCallbackException(dVar, uri, hVar.b(), hVar.f12424b, e11);
            }
        }
    }

    public final byte[] a(UUID uuid, f.a aVar) {
        String str;
        String str2 = aVar.f4662b;
        if (this.f4671c || TextUtils.isEmpty(str2)) {
            str2 = this.f4670b;
        }
        if (!TextUtils.isEmpty(str2)) {
            HashMap hashMap = new HashMap();
            UUID uuid2 = a2.g.f151e;
            if (uuid2.equals(uuid)) {
                str = "text/xml";
            } else if (a2.g.f149c.equals(uuid)) {
                str = "application/json";
            } else {
                str = "application/octet-stream";
            }
            hashMap.put(HttpHeaders.CONTENT_TYPE, str);
            if (uuid2.equals(uuid)) {
                hashMap.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
            }
            synchronized (this.f4672d) {
                hashMap.putAll(this.f4672d);
            }
            return b(this.f4669a, str2, aVar.f4661a, hashMap);
        }
        Map emptyMap = Collections.emptyMap();
        Uri uri = Uri.EMPTY;
        ac.g.k(uri, "The uri must be set.");
        throw new MediaDrmCallbackException(new e2.d(uri, 0L, 1, null, emptyMap, 0L, -1L, null, 0, null), Uri.EMPTY, o0.f35472i, 0L, new IllegalStateException("No license URL"));
    }

    public final byte[] c(f.d dVar) {
        return b(this.f4669a, dVar.f4664b + "&signedRequest=" + y.m(dVar.f4663a), null, Collections.emptyMap());
    }
}
