package g2;

import android.media.MediaCodec;
import d2.y;

/* compiled from: CryptoInfo.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public byte[] f14547a;

    /* renamed from: b, reason: collision with root package name */
    public byte[] f14548b;

    /* renamed from: c, reason: collision with root package name */
    public int f14549c;

    /* renamed from: d, reason: collision with root package name */
    public int[] f14550d;

    /* renamed from: e, reason: collision with root package name */
    public int[] f14551e;

    /* renamed from: f, reason: collision with root package name */
    public int f14552f;

    /* renamed from: g, reason: collision with root package name */
    public int f14553g;
    public int h;

    /* renamed from: i, reason: collision with root package name */
    public final MediaCodec.CryptoInfo f14554i;

    /* renamed from: j, reason: collision with root package name */
    public final a f14555j;

    /* compiled from: CryptoInfo.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final MediaCodec.CryptoInfo f14556a;

        /* renamed from: b, reason: collision with root package name */
        public final MediaCodec.CryptoInfo.Pattern f14557b = new MediaCodec.CryptoInfo.Pattern(0, 0);

        public a(MediaCodec.CryptoInfo cryptoInfo) {
            this.f14556a = cryptoInfo;
        }
    }

    public c() {
        a aVar;
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.f14554i = cryptoInfo;
        if (y.f11361a >= 24) {
            aVar = new a(cryptoInfo);
        } else {
            aVar = null;
        }
        this.f14555j = aVar;
    }
}
