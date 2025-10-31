package v6;

import androidx.annotation.NonNull;
import java.nio.ByteBuffer;
import l6.e;

/* compiled from: ByteBufferRewinder.java */
/* loaded from: classes.dex */
public final class a implements e<ByteBuffer> {

    /* renamed from: a, reason: collision with root package name */
    public final ByteBuffer f33043a;

    /* compiled from: ByteBufferRewinder.java */
    /* renamed from: v6.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0470a implements e.a<ByteBuffer> {
        @Override // l6.e.a
        @NonNull
        public final Class<ByteBuffer> a() {
            return ByteBuffer.class;
        }

        @Override // l6.e.a
        @NonNull
        public final e<ByteBuffer> b(ByteBuffer byteBuffer) {
            return new a(byteBuffer);
        }
    }

    public a(ByteBuffer byteBuffer) {
        this.f33043a = byteBuffer;
    }

    @Override // l6.e
    @NonNull
    public final ByteBuffer a() {
        ByteBuffer byteBuffer = this.f33043a;
        byteBuffer.position(0);
        return byteBuffer;
    }

    @Override // l6.e
    public final void b() {
    }
}
