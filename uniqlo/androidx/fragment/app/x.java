package androidx.fragment.app;

import android.view.View;
import java.nio.ByteBuffer;

/* compiled from: FragmentContainer.java */
/* loaded from: classes.dex */
public abstract class x implements h3.a {
    public static float d(float f10, float f11, float f12) {
        return 1.0f - ((f10 - f12) / (f11 - f12));
    }

    @Override // h3.a
    public androidx.media3.common.m a(h3.b bVar) {
        boolean z10;
        ByteBuffer byteBuffer = bVar.f4390c;
        byteBuffer.getClass();
        if (byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        ac.g.c(z10);
        if (bVar.m()) {
            return null;
        }
        return c(bVar, byteBuffer);
    }

    public abstract androidx.media3.common.m c(h3.b bVar, ByteBuffer byteBuffer);

    public abstract View e(int i10);

    public abstract boolean f();
}
