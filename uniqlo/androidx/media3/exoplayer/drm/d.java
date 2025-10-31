package androidx.media3.exoplayer.drm;

import android.media.MediaDrmException;
import androidx.media3.common.g;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManager;
import androidx.media3.exoplayer.drm.f;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: DummyExoMediaDrm.java */
/* loaded from: classes.dex */
public final class d implements f {
    @Override // androidx.media3.exoplayer.drm.f
    public final Map<String, String> b(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // androidx.media3.exoplayer.drm.f
    public final f.d c() {
        throw new IllegalStateException();
    }

    @Override // androidx.media3.exoplayer.drm.f
    public final g2.b e(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // androidx.media3.exoplayer.drm.f
    public final byte[] f() {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override // androidx.media3.exoplayer.drm.f
    public final void g(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // androidx.media3.exoplayer.drm.f
    public final byte[] j(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // androidx.media3.exoplayer.drm.f
    public final void k(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // androidx.media3.exoplayer.drm.f
    public final f.a l(byte[] bArr, List<g.b> list, int i10, HashMap<String, String> hashMap) {
        throw new IllegalStateException();
    }

    @Override // androidx.media3.exoplayer.drm.f
    public final int m() {
        return 1;
    }

    @Override // androidx.media3.exoplayer.drm.f
    public final boolean n(String str, byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // androidx.media3.exoplayer.drm.f
    public final void a() {
    }

    @Override // androidx.media3.exoplayer.drm.f
    public final void h(byte[] bArr) {
    }

    @Override // androidx.media3.exoplayer.drm.f
    public final void i(DefaultDrmSessionManager.a aVar) {
    }
}
