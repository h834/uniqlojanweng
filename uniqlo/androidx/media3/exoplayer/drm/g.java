package androidx.media3.exoplayer.drm;

import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.media.metrics.LogSessionId;
import android.text.TextUtils;
import androidx.media3.common.g;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManager;
import androidx.media3.exoplayer.drm.f;
import d2.k;
import d2.q;
import d2.y;
import i2.i0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import s3.h;

/* compiled from: FrameworkMediaDrm.java */
/* loaded from: classes.dex */
public final class g implements f {

    /* renamed from: d, reason: collision with root package name */
    public static final a0.f f4665d = new a0.f();

    /* renamed from: a, reason: collision with root package name */
    public final UUID f4666a;

    /* renamed from: b, reason: collision with root package name */
    public final MediaDrm f4667b;

    /* renamed from: c, reason: collision with root package name */
    public int f4668c;

    /* compiled from: FrameworkMediaDrm.java */
    /* loaded from: classes.dex */
    public static class a {
        public static boolean a(MediaDrm mediaDrm, String str) {
            boolean requiresSecureDecoder;
            requiresSecureDecoder = mediaDrm.requiresSecureDecoder(str);
            return requiresSecureDecoder;
        }

        public static void b(MediaDrm mediaDrm, byte[] bArr, i0 i0Var) {
            LogSessionId logSessionId;
            boolean equals;
            MediaDrm.PlaybackComponent playbackComponent;
            i0.a aVar = i0Var.f16847a;
            aVar.getClass();
            logSessionId = LogSessionId.LOG_SESSION_ID_NONE;
            LogSessionId logSessionId2 = aVar.f16849a;
            equals = logSessionId2.equals(logSessionId);
            if (!equals) {
                playbackComponent = mediaDrm.getPlaybackComponent(bArr);
                playbackComponent.getClass();
                playbackComponent.setLogSessionId(logSessionId2);
            }
        }
    }

    public g(UUID uuid) {
        uuid.getClass();
        UUID uuid2 = a2.g.f148b;
        ac.g.b("Use C.CLEARKEY_UUID instead", !uuid2.equals(uuid));
        this.f4666a = uuid;
        MediaDrm mediaDrm = new MediaDrm((y.f11361a >= 27 || !a2.g.f149c.equals(uuid)) ? uuid : uuid2);
        this.f4667b = mediaDrm;
        this.f4668c = 1;
        if (a2.g.f150d.equals(uuid) && "ASUS_Z00AD".equals(y.f11364d)) {
            mediaDrm.setPropertyString("securityLevel", "L3");
        }
    }

    @Override // androidx.media3.exoplayer.drm.f
    public final synchronized void a() {
        int i10 = this.f4668c - 1;
        this.f4668c = i10;
        if (i10 == 0) {
            this.f4667b.release();
        }
    }

    @Override // androidx.media3.exoplayer.drm.f
    public final Map<String, String> b(byte[] bArr) {
        return this.f4667b.queryKeyStatus(bArr);
    }

    @Override // androidx.media3.exoplayer.drm.f
    public final f.d c() {
        MediaDrm.ProvisionRequest provisionRequest = this.f4667b.getProvisionRequest();
        return new f.d(provisionRequest.getDefaultUrl(), provisionRequest.getData());
    }

    @Override // androidx.media3.exoplayer.drm.f
    public final void d(byte[] bArr, i0 i0Var) {
        if (y.f11361a >= 31) {
            try {
                a.b(this.f4667b, bArr, i0Var);
            } catch (UnsupportedOperationException unused) {
                k.f("FrameworkMediaDrm", "setLogSessionId failed.");
            }
        }
    }

    @Override // androidx.media3.exoplayer.drm.f
    public final g2.b e(byte[] bArr) {
        boolean z10;
        int i10 = y.f11361a;
        UUID uuid = this.f4666a;
        if (i10 < 21 && a2.g.f150d.equals(uuid) && "L3".equals(this.f4667b.getPropertyString("securityLevel"))) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (i10 < 27 && a2.g.f149c.equals(uuid)) {
            uuid = a2.g.f148b;
        }
        return new m2.g(uuid, bArr, z10);
    }

    @Override // androidx.media3.exoplayer.drm.f
    public final byte[] f() {
        return this.f4667b.openSession();
    }

    @Override // androidx.media3.exoplayer.drm.f
    public final void g(byte[] bArr, byte[] bArr2) {
        this.f4667b.restoreKeys(bArr, bArr2);
    }

    @Override // androidx.media3.exoplayer.drm.f
    public final void h(byte[] bArr) {
        this.f4667b.closeSession(bArr);
    }

    @Override // androidx.media3.exoplayer.drm.f
    public final void i(final DefaultDrmSessionManager.a aVar) {
        this.f4667b.setOnEventListener(new MediaDrm.OnEventListener() { // from class: m2.h
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i10, int i11, byte[] bArr2) {
                androidx.media3.exoplayer.drm.g gVar = androidx.media3.exoplayer.drm.g.this;
                f.b bVar = aVar;
                gVar.getClass();
                DefaultDrmSessionManager.b bVar2 = DefaultDrmSessionManager.this.f4638y;
                bVar2.getClass();
                bVar2.obtainMessage(i10, bArr).sendToTarget();
            }
        });
    }

    @Override // androidx.media3.exoplayer.drm.f
    public final byte[] j(byte[] bArr, byte[] bArr2) {
        if (a2.g.f149c.equals(this.f4666a) && y.f11361a < 27) {
            try {
                JSONObject jSONObject = new JSONObject(y.m(bArr2));
                StringBuilder sb2 = new StringBuilder("{\"keys\":[");
                JSONArray jSONArray = jSONObject.getJSONArray("keys");
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    if (i10 != 0) {
                        sb2.append(",");
                    }
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                    sb2.append("{\"k\":\"");
                    sb2.append(jSONObject2.getString("k").replace('-', '+').replace('_', '/'));
                    sb2.append("\",\"kid\":\"");
                    sb2.append(jSONObject2.getString("kid").replace('-', '+').replace('_', '/'));
                    sb2.append("\",\"kty\":\"");
                    sb2.append(jSONObject2.getString("kty"));
                    sb2.append("\"}");
                }
                sb2.append("]}");
                bArr2 = y.C(sb2.toString());
            } catch (JSONException e10) {
                k.d("ClearKeyUtil", "Failed to adjust response data: ".concat(y.m(bArr2)), e10);
            }
        }
        return this.f4667b.provideKeyResponse(bArr, bArr2);
    }

    @Override // androidx.media3.exoplayer.drm.f
    public final void k(byte[] bArr) {
        this.f4667b.provideProvisionResponse(bArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x01a9, code lost:
    
        if (r5 != null) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01a3, code lost:
    
        if ("AFTT".equals(r5) == false) goto L86;
     */
    @Override // androidx.media3.exoplayer.drm.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final f.a l(byte[] bArr, List<g.b> list, int i10, HashMap<String, String> hashMap) {
        byte[] bArr2;
        String str;
        g.b bVar;
        int i11;
        boolean z10;
        boolean z11;
        byte[] bArr3;
        String str2;
        UUID uuid = this.f4666a;
        g.b bVar2 = null;
        if (list != null) {
            if (!a2.g.f150d.equals(uuid)) {
                bVar = list.get(0);
            } else {
                if (y.f11361a >= 28 && list.size() > 1) {
                    g.b bVar3 = list.get(0);
                    int i12 = 0;
                    for (int i13 = 0; i13 < list.size(); i13++) {
                        g.b bVar4 = list.get(i13);
                        byte[] bArr4 = bVar4.f3936e;
                        bArr4.getClass();
                        if (y.a(bVar4.f3935d, bVar3.f3935d) && y.a(bVar4.f3934c, bVar3.f3934c)) {
                            if (s3.h.b(bArr4) != null) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (z11) {
                                i12 += bArr4.length;
                            }
                        }
                        z10 = false;
                    }
                    z10 = true;
                    if (z10) {
                        byte[] bArr5 = new byte[i12];
                        int i14 = 0;
                        for (int i15 = 0; i15 < list.size(); i15++) {
                            byte[] bArr6 = list.get(i15).f3936e;
                            bArr6.getClass();
                            int length = bArr6.length;
                            System.arraycopy(bArr6, 0, bArr5, i14, length);
                            i14 += length;
                        }
                        bVar = new g.b(bVar3.f3933b, bVar3.f3934c, bVar3.f3935d, bArr5);
                    }
                }
                for (int i16 = 0; i16 < list.size(); i16++) {
                    g.b bVar5 = list.get(i16);
                    byte[] bArr7 = bVar5.f3936e;
                    bArr7.getClass();
                    h.a b9 = s3.h.b(bArr7);
                    if (b9 == null) {
                        i11 = -1;
                    } else {
                        i11 = b9.f30387b;
                    }
                    int i17 = y.f11361a;
                    if ((i17 < 23 && i11 == 0) || (i17 >= 23 && i11 == 1)) {
                        bVar = bVar5;
                        break;
                    }
                }
                bVar = list.get(0);
            }
            byte[] bArr8 = bVar.f3936e;
            bArr8.getClass();
            UUID uuid2 = a2.g.f151e;
            if (uuid2.equals(uuid)) {
                byte[] c10 = s3.h.c(uuid, bArr8);
                if (c10 != null) {
                    bArr8 = c10;
                }
                q qVar = new q(bArr8);
                int i18 = qVar.i();
                short k10 = qVar.k();
                short k11 = qVar.k();
                if (k10 == 1 && k11 == 1) {
                    short k12 = qVar.k();
                    Charset charset = wd.d.f34172e;
                    String t7 = qVar.t(k12, charset);
                    if (!t7.contains("<LA_URL>")) {
                        int indexOf = t7.indexOf("</DATA>");
                        if (indexOf == -1) {
                            k.f("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
                        }
                        String str3 = t7.substring(0, indexOf) + "<LA_URL>https://x</LA_URL>" + t7.substring(indexOf);
                        int i19 = i18 + 52;
                        ByteBuffer allocate = ByteBuffer.allocate(i19);
                        allocate.order(ByteOrder.LITTLE_ENDIAN);
                        allocate.putInt(i19);
                        allocate.putShort(k10);
                        allocate.putShort(k11);
                        allocate.putShort((short) (str3.length() * 2));
                        allocate.put(str3.getBytes(charset));
                        bArr8 = allocate.array();
                    }
                } else {
                    k.e("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
                }
                bArr8 = s3.h.a(uuid2, null, bArr8);
            }
            int i20 = y.f11361a;
            if (i20 >= 23 || !a2.g.f150d.equals(uuid)) {
                if (uuid2.equals(uuid) && "Amazon".equals(y.f11363c)) {
                    String str4 = y.f11364d;
                    if (!"AFTB".equals(str4)) {
                        if (!"AFTS".equals(str4)) {
                            if (!"AFTM".equals(str4)) {
                            }
                        }
                    }
                }
                bArr3 = bArr8;
                String str5 = bVar.f3935d;
                if (i20 < 26 && a2.g.f149c.equals(uuid) && ("video/mp4".equals(str5) || "audio/mp4".equals(str5))) {
                    str2 = "cenc";
                } else {
                    str2 = str5;
                }
                str = str2;
                bArr2 = bArr3;
                bVar2 = bVar;
            }
            bArr3 = s3.h.c(uuid, bArr8);
        } else {
            bArr2 = null;
            str = null;
        }
        MediaDrm.KeyRequest keyRequest = this.f4667b.getKeyRequest(bArr, bArr2, str, i10, hashMap);
        byte[] data = keyRequest.getData();
        if (a2.g.f149c.equals(uuid) && y.f11361a < 27) {
            data = y.C(y.m(data).replace('+', '-').replace('/', '_'));
        }
        String defaultUrl = keyRequest.getDefaultUrl();
        if ("<LA_URL>https://x</LA_URL>".equals(defaultUrl) || (y.f11361a == 33 && "https://default.url".equals(defaultUrl))) {
            defaultUrl = "";
        }
        if (TextUtils.isEmpty(defaultUrl) && bVar2 != null) {
            String str6 = bVar2.f3934c;
            if (!TextUtils.isEmpty(str6)) {
                defaultUrl = str6;
            }
        }
        if (y.f11361a >= 23) {
            keyRequest.getRequestType();
        }
        return new f.a(defaultUrl, data);
    }

    @Override // androidx.media3.exoplayer.drm.f
    public final int m() {
        return 2;
    }

    @Override // androidx.media3.exoplayer.drm.f
    public final boolean n(String str, byte[] bArr) {
        if (y.f11361a >= 31) {
            return a.a(this.f4667b, str);
        }
        try {
            MediaCrypto mediaCrypto = new MediaCrypto(this.f4666a, bArr);
            try {
                return mediaCrypto.requiresSecureDecoderComponent(str);
            } finally {
                mediaCrypto.release();
            }
        } catch (MediaCryptoException unused) {
            return true;
        }
    }
}
