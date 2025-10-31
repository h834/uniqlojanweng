package androidx.media3.exoplayer.drm;

import androidx.media3.common.g;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManager;
import i2.i0;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* compiled from: ExoMediaDrm.java */
/* loaded from: classes.dex */
public interface f {

    /* compiled from: ExoMediaDrm.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final byte[] f4661a;

        /* renamed from: b, reason: collision with root package name */
        public final String f4662b;

        public a(String str, byte[] bArr) {
            this.f4661a = bArr;
            this.f4662b = str;
        }
    }

    /* compiled from: ExoMediaDrm.java */
    /* loaded from: classes.dex */
    public interface b {
    }

    /* compiled from: ExoMediaDrm.java */
    /* loaded from: classes.dex */
    public interface c {
        f c(UUID uuid);
    }

    /* compiled from: ExoMediaDrm.java */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        public final byte[] f4663a;

        /* renamed from: b, reason: collision with root package name */
        public final String f4664b;

        public d(String str, byte[] bArr) {
            this.f4663a = bArr;
            this.f4664b = str;
        }
    }

    void a();

    Map<String, String> b(byte[] bArr);

    d c();

    g2.b e(byte[] bArr);

    byte[] f();

    void g(byte[] bArr, byte[] bArr2);

    void h(byte[] bArr);

    void i(DefaultDrmSessionManager.a aVar);

    byte[] j(byte[] bArr, byte[] bArr2);

    void k(byte[] bArr);

    a l(byte[] bArr, List<g.b> list, int i10, HashMap<String, String> hashMap);

    int m();

    boolean n(String str, byte[] bArr);

    default void d(byte[] bArr, i0 i0Var) {
    }
}
