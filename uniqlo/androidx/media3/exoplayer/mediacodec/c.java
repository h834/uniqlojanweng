package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import androidx.media3.common.i;
import java.nio.ByteBuffer;

/* compiled from: MediaCodecAdapter.java */
/* loaded from: classes.dex */
public interface c {

    /* compiled from: MediaCodecAdapter.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final d f4858a;

        /* renamed from: b, reason: collision with root package name */
        public final MediaFormat f4859b;

        /* renamed from: c, reason: collision with root package name */
        public final i f4860c;

        /* renamed from: d, reason: collision with root package name */
        public final Surface f4861d;

        /* renamed from: e, reason: collision with root package name */
        public final MediaCrypto f4862e;

        public a(d dVar, MediaFormat mediaFormat, i iVar, Surface surface, MediaCrypto mediaCrypto) {
            this.f4858a = dVar;
            this.f4859b = mediaFormat;
            this.f4860c = iVar;
            this.f4861d = surface;
            this.f4862e = mediaCrypto;
        }
    }

    /* compiled from: MediaCodecAdapter.java */
    /* loaded from: classes.dex */
    public interface b {
        c a(a aVar);
    }

    /* compiled from: MediaCodecAdapter.java */
    /* renamed from: androidx.media3.exoplayer.mediacodec.c$c, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0048c {
    }

    void a();

    void b();

    void c(InterfaceC0048c interfaceC0048c, Handler handler);

    MediaFormat d();

    void e(Bundle bundle);

    void f(int i10, long j10);

    void flush();

    int g();

    void h(int i10, g2.c cVar, long j10);

    int i(MediaCodec.BufferInfo bufferInfo);

    void j(int i10, int i11, int i12, long j10);

    void k(int i10, boolean z10);

    void l(int i10);

    ByteBuffer m(int i10);

    void n(Surface surface);

    ByteBuffer o(int i10);
}
