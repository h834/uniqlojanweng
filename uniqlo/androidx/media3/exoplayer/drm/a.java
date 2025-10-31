package androidx.media3.exoplayer.drm;

import android.net.Uri;
import androidx.media3.common.k;
import androidx.media3.datasource.c;
import d2.y;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import xd.u;
import xd.x;
import xd.z0;

/* compiled from: DefaultDrmSessionManagerProvider.java */
/* loaded from: classes.dex */
public final class a implements m2.c {

    /* renamed from: a, reason: collision with root package name */
    public final Object f4650a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public k.d f4651b;

    /* renamed from: c, reason: collision with root package name */
    public DefaultDrmSessionManager f4652c;

    public static DefaultDrmSessionManager b(k.d dVar) {
        String uri;
        byte[] bArr;
        c.a aVar = new c.a();
        aVar.f4385b = null;
        Uri uri2 = dVar.f4049b;
        if (uri2 == null) {
            uri = null;
        } else {
            uri = uri2.toString();
        }
        h hVar = new h(uri, dVar.f4053f, aVar);
        u<String, String> uVar = dVar.f4050c;
        x xVar = uVar.f35511a;
        if (xVar == null) {
            xVar = uVar.e();
            uVar.f35511a = xVar;
        }
        z0 it = xVar.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            str.getClass();
            str2.getClass();
            synchronized (hVar.f4672d) {
                hVar.f4672d.put(str, str2);
            }
        }
        HashMap hashMap = new HashMap();
        UUID uuid = a2.g.f147a;
        androidx.media3.exoplayer.upstream.a aVar2 = new androidx.media3.exoplayer.upstream.a();
        UUID uuid2 = dVar.f4048a;
        a0.f fVar = g.f4665d;
        uuid2.getClass();
        boolean z10 = dVar.f4051d;
        boolean z11 = dVar.f4052e;
        int[] d5 = ae.a.d(dVar.f4054g);
        for (int i10 : d5) {
            boolean z12 = true;
            if (i10 != 2 && i10 != 1) {
                z12 = false;
            }
            ac.g.c(z12);
        }
        DefaultDrmSessionManager defaultDrmSessionManager = new DefaultDrmSessionManager(uuid2, fVar, hVar, hashMap, z10, (int[]) d5.clone(), z11, aVar2, 300000L);
        byte[] bArr2 = dVar.h;
        if (bArr2 != null) {
            bArr = Arrays.copyOf(bArr2, bArr2.length);
        } else {
            bArr = null;
        }
        ac.g.i(defaultDrmSessionManager.f4627m.isEmpty());
        defaultDrmSessionManager.f4635v = 0;
        defaultDrmSessionManager.f4636w = bArr;
        return defaultDrmSessionManager;
    }

    @Override // m2.c
    public final c a(k kVar) {
        DefaultDrmSessionManager defaultDrmSessionManager;
        kVar.f4015b.getClass();
        k.d dVar = kVar.f4015b.f4081c;
        if (dVar != null && y.f11361a >= 18) {
            synchronized (this.f4650a) {
                if (!y.a(dVar, this.f4651b)) {
                    this.f4651b = dVar;
                    this.f4652c = b(dVar);
                }
                defaultDrmSessionManager = this.f4652c;
                defaultDrmSessionManager.getClass();
            }
            return defaultDrmSessionManager;
        }
        return c.f4658a;
    }
}
